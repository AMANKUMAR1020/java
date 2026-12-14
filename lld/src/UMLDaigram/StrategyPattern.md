# Strategy Pattern

**Intent:** Define a family of interchangeable algorithms, put each in its own class, and let the client swap them at **runtime** — without the context class knowing or caring which one is active.

In one line: **same goal, swappable "how."**

---

## The Analogy: Getting to the Airport ✈️

You need to reach the airport. The **goal never changes** — "get me to Terminal 3." But the *way* does:

- 🚗 Drive your car — fast, but parking costs
- 🚕 Hail a taxi — door-to-door, expensive
- 🚌 Take the bus — cheap, slow
- 🚲 Bike — free, sweaty

You choose based on the situation (rush hour → metro, heavy luggage → taxi), and you can **switch mid-journey** — if the bus breaks down, you call a cab. And crucially: *you don't need to know how a bus engine works* to ride it. You just execute the plan.

| Analogy | In the code |
|---|---|
| "Get me to the airport" — fixed goal | `checkout(amount)` — fixed flow |
| Car / taxi / bus / bike | `CreditCard` / `PayPal` / `Upi` — strategies |
| Choosing the vehicle at the curb, switching mid-trip | `setStrategy(...)` at runtime |
| You don't know vehicle internals | Context knows only the `pay(amount)` contract |
| New metro line opens → city changed, your goal didn't | New strategy class → **zero** changes to `Checkout` |

---

## UML Class Diagram

```
                     ┌─────────────────────────────┐
                     │      «interface»            │
                     │      PaymentStrategy        │
                     ├─────────────────────────────┤
                     │ + pay(amount: int): void    │
                     └──────────────▲──────────────┘
                                    │ implements (dashed = realization)
          ┌─────────────────────────┼──────────────────────────┐
          │                         │                          │
┌─────────┴─────────┐    ┌──────────┴─────────┐     ┌──────────┴────────┐
│ CreditCardPayment │    │   PayPalPayment    │     │    UpiPayment     │
├───────────────────┤    ├────────────────────┤     ├───────────────────┤
│ - cardNumber: Str │    │ - email: String    │     │ - upiId: String   │
├───────────────────┤    ├────────────────────┤     ├───────────────────┤
│ + pay(amount)     │    │ + pay(amount)      │     │ + pay(amount)     │
└───────────────────┘    └────────────────────┘     └───────────────────┘

┌──────────────────────────────────┐
│         Checkout «Context»       │──── has-a ────► PaymentStrategy
├──────────────────────────────────┤   (solid diamond = composition,
│ - strategy: PaymentStrategy      │    the strategy is SWAPPABLE)
├──────────────────────────────────┤
│ + setStrategy(s: PaymentStrategy)│
│ + checkout(amount: int)          │
│      → strategy.pay(amount)      │
└──────────────────────────────────┘
```

**Flow:** `Checkout` holds *one* strategy reference → client calls `setStrategy()` to swap → `checkout()` delegates via the interface. No `if/else` anywhere.

---

## Simple Code (Java, runnable as-is)

### ❌ Before — the problem this solves

```java
// One method that grows forever. Every new payment method edits this file.
void checkout(String method, int amount) {
    if (method.equals("card"))        { /* card logic */ }
    else if (method.equals("paypal")) { /* paypal logic */ }
    else if (method.equals("upi"))    { /* upi logic */ }
    // ...violates Open/Closed, untestable in isolation
}
```

### ✅ After — Strategy

```java
/* ── Strategy interface: the contract every algorithm obeys ── */
interface PaymentStrategy {
    void pay(int amount);
}

/* ── Concrete strategies: each algorithm in its own class ── */
class CreditCardPayment implements PaymentStrategy {
    private final String cardNumber;
    CreditCardPayment(String cardNumber) { this.cardNumber = cardNumber; }

    @Override public void pay(int amount) {
        System.out.println("Paid $" + amount
            + " using Credit Card (**** " + cardNumber.substring(12) + ")");
    }
}

class PayPalPayment implements PaymentStrategy {
    private final String email;
    PayPalPayment(String email) { this.email = email; }

    @Override public void pay(int amount) {
        System.out.println("Paid $" + amount + " using PayPal account " + email);
    }
}

class UpiPayment implements PaymentStrategy {
    private final String upiId;
    UpiPayment(String upiId) { this.upiId = upiId; }

    @Override public void pay(int amount) {
        System.out.println("Paid $" + amount + " using UPI (" + upiId + ")");
    }
}

/* ── Context: fixed flow, swappable algorithm ── */
class Checkout {
    private PaymentStrategy strategy;              // has-a strategy

    void setStrategy(PaymentStrategy strategy) {   // ← swap at runtime
        this.strategy = strategy;
    }

    void checkout(int amount) {
        if (strategy == null)
            throw new IllegalStateException("Select a payment method first");
        strategy.pay(amount);                      // ← delegate, no if/else
    }
}

/* ── Demo ── */
public class StrategyDemo {
    public static void main(String[] args) {
        Checkout checkout = new Checkout();

        checkout.setStrategy(new CreditCardPayment("1234567812345678"));
        checkout.checkout(250);                    // pay by card

        checkout.setStrategy(new PayPalPayment("alice@mail.com"));
        checkout.checkout(120);                    // switch mid-"journey"

        checkout.setStrategy(new UpiPayment("alice@upi"));
        checkout.checkout(80);                     // and again
    }
}
```

**Output:**

```
Paid $250 using Credit Card (**** 5678)
Paid $120 using PayPal account alice@mail.com
Paid $80 using UPI (alice@upi)
```

**Bonus (Java 8+):** one-method strategies can be lambdas — no class needed:

```java
checkout.setStrategy(amount -> System.out.println("Paid $" + amount + " with crypto"));
checkout.checkout(500);
```

---

## Sequence — one checkout

```
 Client            Checkout              strategy:CreditCard
   │  setStrategy(card)  │                      │
   ├────────────────────►│ strategy = card      │
   │  checkout(250)      │                      │
   ├────────────────────►│   pay(250)           │
   │                     ├─────────────────────►│  "Paid $250 …card"
   │◄────────────────────┤◄─────────────────────┤
   │                     │
   │  setStrategy(paypal)│      ← swap WITHOUT touching Checkout
   ├────────────────────►│
   │  checkout(120)      │   pay(120) → different algorithm, same call site
```

---

## Key points

| | |
|---|---|
| ✅ Eliminates big `if/else` / `switch` on algorithm choice | Choice becomes an *object*, not a branch |
| ✅ Open/Closed | New algorithm = new class, context untouched |
| ✅ Each strategy is unit-testable in isolation | Just implement the interface and call `pay` |
| ✅ Runtime swap | Change behavior of a live object (mid-"journey") |
| ❌ More classes/objects than a plain `switch` | Overkill for 2 trivially-stable options |
| ❌ Client must *know* the strategies to pick one | Choice logic still lives somewhere |
| 💡 Core principle | **Favor composition over inheritance** — `Checkout` *has-a* strategy instead of being subclassed into `CardCheckout`, `PaypalCheckout`, … |

## Typical real uses

- **Compression:** `ZipStrategy` / `GzipStrategy` / `BrotliStrategy`
- **Route planning:** fastest / shortest / scenic (Google Maps' mode switch = literal Strategy UI)
- **Retry policies:** fixed backoff vs exponential vs jitter
- **Sorting:** comparator you pass to `list.sort(...)` — the JDK's own Strategy

## Strategy vs Visitor (from earlier in this thread)

| | Strategy | Visitor |
|---|---|---|
| Question | "Which **one** algorithm runs behind this method?" | "Which **operation** applies to **each type** in a hierarchy?" |
| Axis | Swaps implementations of a single behavior (1 × 1) | Adds whole operations across many element types (N × M, double dispatch) |
| Analogy | Picking your vehicle to the airport | A new inspection program touring every building type |

**One-line summary:** Strategy = put the varying "how" behind a stable interface and inject it — the object's *what* stays fixed while its *how* travels.