# State Pattern

**Intent:** Allow an object to change its behavior when its internal state changes. From the outside, it will *look like* the object changed its class.

In one line: **same object, same buttons — but what the buttons do depends on the object's current "mood."**

---

## The Analogy: A Vending Machine 🥤

A vending machine lives in a few **internal states**: `IDLE`, `HAS_COIN`, `SOLD_OUT`. You — the customer — only ever do two things: **insert a coin** and **press the button**. Yet the *same physical action* produces completely different outcomes:

| Your action | Machine in `IDLE` | Machine in `HAS_COIN` | Machine in `SOLD_OUT` |
|---|---|---|---|
| 🪙 Insert coin | ✔ accepts, → `HAS_COIN` | ✘ "already have one" | ✘ returns coin |
| 🔘 Press button | ✘ "insert a coin first" | ✔ dispenses, → `IDLE`/`SOLD_OUT` | ✘ "nothing left" |

Crucially:
- **You never tell the machine which state to be in** — it transitions itself.
- The machine's *rules* live in the states: `HAS_COIN` knows it should dispense and then decide where to go next.
- Adding a new state (say `MAINTENANCE`) doesn't rewrite the machine's mechanics.

| Analogy | In the code |
|---|---|
| The machine | `VendingMachine` — the **Context** |
| `IDLE` / `HAS_COIN` / `SOLD_OUT` | Concrete **State** classes |
| Insert coin / press button | Actions — same method names on every state |
| Machine moving itself between states | `setState(...)` called **from inside states** |
| Customer just presses buttons | Client calls context methods, never touches states |

---

## State Transition Diagram

Every State pattern has one of these — draw it first, code second:

```
                insertCoin                pressButton
   ┌────────┐ ─────────────► ┌──────────┐ ─────────────► ┌────────┐
   │  IDLE  │                │ HAS_COIN │                │  IDLE  │
   └────────┘ ◄───────────── └────┬─────┘   (stock > 0)  └────────┘
        ▲       dispensed,        │ pressButton
        │       stock > 0         │
        │                         ▼
        │        stock hit 0  ┌──────────┐
        └─────────────────────┤ SOLD_OUT │   every action rejected
                              └──────────┘
```

---

## UML Class Diagram

```
                          ┌────────────────────────────────┐
                          │   «interface» VendingState     │
                          ├────────────────────────────────┤
                          │ + insertCoin(): void           │
                          │ + pressButton(): void          │
                          └───────▲──────────▲────────▲────┘
                                  ┆          ┆        ┆
                                ▲┄┄          ▲        ┄┄┄┄▲
                                ┆            ┆            ┆
              ┌─────────────────┴──┐  ┌──────┴─────────┐ ┌┴────────────────┐
              │     IdleState      │  │  HasCoinState  │ │   SoldOutState  │
              ├────────────────────┤  ├────────────────┤ ├─────────────────┤
              │ - machine          │  │ - machine      │ │ - machine       │ ← back-ref
              ├────────────────────┤  ├────────────────┤ ├─────────────────┤
              │ + insertCoin()     │  │ + insertCoin() │ │ + insertCoin()  │
              │    setState(hasCoin)  │ + pressButton()│ │   (reject all)  │
              │ + pressButton()    │  │    dispense +  │ │ + pressButton() │
              │    (reject)        │  │    setState(…) │ │                 │
              └────────────────────┘  └────────────────┘ └─────────────────┘

   ┌─────────────────────────────────────────────┐
   │        VendingMachine  «Context»            │
   ├─────────────────────────────────────────────┤
   │ - state: VendingState      ← current state │──── has-a ────► VendingState
   │ + stock: int                                │   (swappable reference —
   │ + idle, hasCoin, soldOut   ← the state set  │    states call setState)
   ├─────────────────────────────────────────────┤
   │ + insertCoin()  → state.insertCoin()        │ ← delegates, no if/else
   │ + pressButton() → state.pressButton()       │
   │ + setState(s: VendingState)                 │ ← only states use this
   └─────────────────────────────────────────────┘
```

**The signature detail:** concrete states hold a **back-reference to the context** so *they* can trigger the next transition. The context never decides where to go — the current state does.

---

## Code (Java, runnable as-is)

### ❌ Before — the problem this solves

```java
class UglyMachine {
    String state = "IDLE";

    void insertCoin() {
        switch (state) {
            case "IDLE"     -> state = "HAS_COIN";
            case "HAS_COIN" -> { /* return coin */ }
            case "SOLD_OUT" -> { /* return coin */ }
        }
    }
    void pressButton() {
        switch (state) {
            case "IDLE"     -> { /* warn */ }
            case "HAS_COIN" -> { dispense(); state = stock > 0 ? "IDLE" : "SOLD_OUT"; }
            case "SOLD_OUT" -> { /* warn */ }
        }
    }
}
```

Every action = one branch per state. **n states × m actions = n×m branches**, and a new state means editing *every* method.

### ✅ After — State pattern

```java
/* ── State interface: one method per user action ── */
interface VendingState {
    void insertCoin();
    void pressButton();
}

/* ── Context ── */
class VendingMachine {
    // all states created once and shared
    final VendingState idle    = new IdleState(this);
    final VendingState hasCoin = new HasCoinState(this);
    final VendingState soldOut = new SoldOutState(this);

    private VendingState state;
    int stock;

    VendingMachine(int stock) {
        this.stock = stock;
        this.state = stock > 0 ? idle : soldOut;
    }

    void setState(VendingState s) { this.state = s; }     // states drive transitions

    void insertCoin()  { state.insertCoin();  }           // pure delegation
    void pressButton() { state.pressButton(); }
}

/* ── Concrete states: behavior + transition rules together ── */
class IdleState implements VendingState {
    private final VendingMachine m;
    IdleState(VendingMachine m) { this.m = m; }

    @Override public void insertCoin() {
        System.out.println("OK   Coin accepted");
        m.setState(m.hasCoin);                            // → transition
    }
    @Override public void pressButton() {
        System.out.println("DENY Insert a coin first");
    }
}

class HasCoinState implements VendingState {
    private final VendingMachine m;
    HasCoinState(VendingMachine m) { this.m = m; }

    @Override public void insertCoin() {
        System.out.println("DENY Coin already inserted");
    }
    @Override public void pressButton() {
        System.out.println("OK   Dispensing product…");
        m.stock--;
        m.setState(m.stock > 0 ? m.idle : m.soldOut);     // → chooses next state
    }
}

class SoldOutState implements VendingState {
    private final VendingMachine m;
    SoldOutState(VendingMachine m) { this.m = m; }

    @Override public void insertCoin()  { System.out.println("DENY Sold out — coin returned"); }
    @Override public void pressButton() { System.out.println("DENY Nothing to dispense"); }
}

/* ── Demo: the customer never mentions a state ── */
public class StateDemo {
    public static void main(String[] args) {
        VendingMachine machine = new VendingMachine(1);

        machine.pressButton();   // DENY Insert a coin first      (IDLE)
        machine.insertCoin();    // OK   Coin accepted            (→ HAS_COIN)
        machine.insertCoin();    // DENY Coin already inserted
        machine.pressButton();   // OK   Dispensing product…      (stock hit 0 → SOLD_OUT)
        machine.insertCoin();    // DENY Sold out — coin returned
    }
}
```

**Output:**

```
DENY Insert a coin first
OK   Coin accepted
DENY Coin already inserted
OK   Dispensing product…
DENY Sold out — coin returned
```

---

## Sequence — a full purchase cycle

```
 User            Machine          IdleState         HasCoinState
  │ insertCoin()     │                 │                   │
  ├─────────────────►│ state.insertCoin()                  │
  │                  ├────────────────►│                   │
  │                  │   setState(m.hasCoin)               │
  │                  │◄────────────────┤                   │
  │ pressButton()    │  (current state is now HAS_COIN)    │
  ├─────────────────►│ state.pressButton()                 │
  │                  ├────────────────────────────────────►│
  │                  │        dispense; stock--            │
  │                  │        setState(m.idle)             │
  │                  │◄────────────────────────────────────┤
```

Same two calls every cycle — the *object they land on* changes, so the behavior changes.

---

## Key points

| | |
|---|---|
| ✅ Kills `switch`-on-state scattered across methods | Each state's behavior is localized in one class |
| ✅ Transition rules are explicit | They live where they apply — inside states |
| ✅ Open/Closed for *states* | New state = new class (`MAINTENANCE`), other states untouched |
| ✅ Impossible states become unrepresentable | There is no "HAS_COIN but also SOLD_OUT" — one state at a time |
| ❌ More classes | Overkill for a simple boolean flag |
| ❌ States knowing each other = coupling | Transitions are wired into state code |
| 💡 For large flat machines | An `enum` + `switch`, or a state-machine library (Spring Statemachine), may be simpler — reserve the pattern for when state-specific behavior is *substantial* |

## Real-world uses

- **Order lifecycle:** cart → paid → shipped → delivered → refunded (each state defines which actions are legal)
- **Media player:** playing / paused / stopped — the same "play button" does three things
- **TCP connection** (the GoF example): listen / established / closed
- **Game characters:** grounded / jumping / ducking — same input key, different move
- **Workflow/approval engines:** draft → review → approved, with per-state permissions

## State vs Strategy — the classic trap ⚠️

Their UML is nearly identical: a context delegating to a polymorphic object it holds. The difference is *who steers*:

| | Strategy | State |
|---|---|---|
| Question | "Which **algorithm** should I use?" | "What **phase** am I in right now?" |
| Who sets the inner object | **Client**, explicitly (`setStrategy`) | **States themselves**, via transitions |
| Do inner objects know each other? | No — fully independent | Yes — `IdleState` references `hasCoin` |
| Client awareness | Must understand the options | Usually unaware states exist |
| Analogy (this thread) | Picking your vehicle to the airport | The vending machine's internal mode |
| Inner object lifetime | Often swapped per call | Persists; object flows between states |

And versus **Visitor** (earlier in this thread): Visitor adds *operations* across a *type hierarchy* via double dispatch; State swaps the *entire behavior* of *one object* as it moves through a lifecycle.

**One-line summary:** State = extract each "mode" of an object into its own class, let the current mode hold the behavior, and let modes hand control to each other — so the object's behavior changes as if it changed class, while clients just keep pressing the same buttons.