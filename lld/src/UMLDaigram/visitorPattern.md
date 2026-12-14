## visiter Pattern

``` java
import java.util.ArrayList;
import java.util.List;

public class InfraScanDemo {

    /* ════════ 1. ELEMENT LAYER — frozen infra model ════════ */

    interface Resource {
        void accept(ResourceVisitor v);              // the "front desk"
    }

    interface ResourceVisitor {
        void visitVm(VirtualMachine vm);
        void visitDb(Database db);
        void visitBucket(StorageBucket bucket);

        // traversal hooks — default no-op, so existing passes never break
        default boolean enterGroup(ResourceGroup g) { return true; }
        default void exitGroup(ResourceGroup g) { }
    }

    static final class VirtualMachine implements Resource {
        final String id, env; final int vcpu; final boolean publicIp;
        VirtualMachine(String id, String env, int vcpu, boolean publicIp) {
            this.id = id; this.env = env; this.vcpu = vcpu; this.publicIp = publicIp;
        }
        @Override public void accept(ResourceVisitor v) { v.visitVm(this); }
    }

    static final class Database implements Resource {
        final String id, env; final boolean encrypted; final double gb;
        Database(String id, String env, boolean encrypted, double gb) {
            this.id = id; this.env = env; this.encrypted = encrypted; this.gb = gb;
        }
        @Override public void accept(ResourceVisitor v) { v.visitDb(this); }
    }

    static final class StorageBucket implements Resource {
        final String id, env; final boolean publicRead; final double gb;
        StorageBucket(String id, String env, boolean publicRead, double gb) {
            this.id = id; this.env = env; this.publicRead = publicRead; this.gb = gb;
        }
        @Override public void accept(ResourceVisitor v) { v.visitBucket(this); }
    }

    /* Composite: account/region grouping — makes subtree pruning possible */
    static final class ResourceGroup implements Resource {
        final String id; final String env;   // null env = "unknown / inherit"
        final List<Resource> children;
        ResourceGroup(String id, String env, List<Resource> children) {
            this.id = id; this.env = env; this.children = children;
        }
        @Override public void accept(ResourceVisitor v) {
            if (v.enterGroup(this)) {                  // visitor may prune
                children.forEach(c -> c.accept(v));
                v.exitGroup(this);
            }
        }
    }

    /* ════════ 2. PASS LAYER — visitors, grows freely ════════ */

    static final class SecurityAuditPass implements ResourceVisitor {
        final List<String> findings = new ArrayList<>();
        @Override public void visitVm(VirtualMachine vm) {
            if (vm.publicIp && vm.env.equals("prod"))
                findings.add("HIGH  " + vm.id + ": prod VM exposed to the internet");
        }
        @Override public void visitDb(Database db) {
            if (!db.encrypted)
                findings.add("CRIT  " + db.id + ": database not encrypted at rest");
        }
        @Override public void visitBucket(StorageBucket b) {
            if (b.publicRead)
                findings.add("HIGH  " + b.id + ": bucket is world-readable");
        }
    }

    static final class CostEstimatorPass implements ResourceVisitor {
        double monthlyUsd;
        @Override public void visitVm(VirtualMachine vm)   { monthlyUsd += vm.vcpu * 12.50; }
        @Override public void visitDb(Database db)         { monthlyUsd += db.gb * 0.23; }
        @Override public void visitBucket(StorageBucket b) { monthlyUsd += b.gb * 0.023; }
    }

    /* ════════ 3. MIDDLEWARE — composable visitor chain ════════ */

    /* Forwards to the next pass only for matching env.
       Prunes whole subtrees when the group's env can't match (SKIP_SUBTREE). */
    static final class EnvFilter implements ResourceVisitor {
        private final String env; private final ResourceVisitor next;
        EnvFilter(String env, ResourceVisitor next) { this.env = env; this.next = next; }
        private boolean match(String e) { return env.equals(e); }

        @Override public boolean enterGroup(ResourceGroup g) {
            return (g.env == null || match(g.env)) && next.enterGroup(g);
        }
        @Override public void exitGroup(ResourceGroup g)   { next.exitGroup(g); }
        @Override public void visitVm(VirtualMachine vm)   { if (match(vm.env)) next.visitVm(vm); }
        @Override public void visitDb(Database db)         { if (match(db.env)) next.visitDb(db); }
        @Override public void visitBucket(StorageBucket b) { if (match(b.env))  next.visitBucket(b); }
    }

    /* Fan-out: ONE traversal drives MANY passes.
       Critical when the tree came from a slow cloud API — walk it once. */
    static final class FanOutVisitor implements ResourceVisitor {
        private final List<ResourceVisitor> passes;
        FanOutVisitor(ResourceVisitor... passes) { this.passes = List.of(passes); }

        @Override public boolean enterGroup(ResourceGroup g) {
            boolean any = false;
            for (ResourceVisitor p : passes) if (p.enterGroup(g)) any = true;
            return any;                          // descend if ANY pass wants in
        }
        @Override public void exitGroup(ResourceGroup g)   { passes.forEach(p -> p.exitGroup(g)); }
        @Override public void visitVm(VirtualMachine vm)   { passes.forEach(p -> p.visitVm(vm)); }
        @Override public void visitDb(Database db)         { passes.forEach(p -> p.visitDb(db)); }
        @Override public void visitBucket(StorageBucket b) { passes.forEach(p -> p.visitBucket(b)); }
    }

    /* ════════ 4. WIRING ════════ */

    public static void main(String[] args) {
        Resource infra = new ResourceGroup("root", null, List.of(
            new ResourceGroup("acct-prod", "prod", List.of(
                new VirtualMachine("vm-web-1",   "prod", 8, true),
                new Database       ("db-orders", "prod", false, 500)
            )),
            new ResourceGroup("acct-dev", "dev", List.of(
                new VirtualMachine ("vm-dev-1",   "dev", 2, false),
                new StorageBucket  ("bucket-logs","dev", false, 1200)
            ))
        ));

        SecurityAuditPass security = new SecurityAuditPass();
        CostEstimatorPass  cost    = new CostEstimatorPass();
        PublicAssetPass    exposure = new PublicAssetPass();

        ResourceVisitor pipeline = new FanOutVisitor(
            new EnvFilter("prod", security),   // pass 1: audit prod ONLY
            cost,                              // pass 2: cost across ALL envs
            exposure                           // pass 3: brand-new requirement
        );

        infra.accept(pipeline);                // ← one walk drives all three

        System.out.println("── Security findings (prod) ──");
        security.findings.forEach(f -> System.out.println("  " + f));
        System.out.printf("── Est. monthly cost (all envs): $%,.2f%n", cost.monthlyUsd);
        System.out.println("── Public-facing assets: " + exposure.count);
    }

    /* Tomorrow's new requirement = one new class. Model never changes. */
    static final class PublicAssetPass implements ResourceVisitor {
        int count;
        @Override public void visitVm(VirtualMachine vm)   { if (vm.publicIp)  count++; }
        @Override public void visitBucket(StorageBucket b) { if (b.publicRead) count++; }
        @Override public void visitDb(Database db)         { /* DBs are never public */ }
    }
}
```


# Visitor Pattern — UML Diagrams

**Legend used throughout:**

```
───▶  association ("knows about")          ┄┄▲  realization (implements)
┄┄▶   dependency ("uses temporarily")      ──◇  aggregation (has-a, shared)
──◆   composition (owns)
```

---

## ① Canonical GoF Class Diagram (abstract form)

This is the textbook structure — memorize this shape:

```
                        THE VISITOR HIERARCHY (grows: new operations)
                        ════════════════════════════════════════════

                          ┌──────────────────────────────┐
                          │     «interface» Visitor      │
                          ├──────────────────────────────┤
                          │ + visitA(a: ElementA): void  │
                          │ + visitB(b: ElementB): void  │
                          └─────────▲──────────▲─────────┘
                                    ┆          ┆
                     implements ┄┄▲ ┆          ┆ ┄┄▲ implements
                                 ┆             ┆
              ┌──────────────────┴─────┐  ┌────┴───────────────────┐
              │   ConcreteVisitor1     │  │   ConcreteVisitor2     │
              ├────────────────────────┤  ├────────────────────────┤
              │ - state1               │  │ - state2               │
              ├────────────────────────┤  ├────────────────────────┤
              │ + visitA(a) { op 1a }  │  │ + visitA(a) { op 2a }  │
              │ + visitB(b) { op 1b }  │  │ + visitB(b) { op 2b }  │
              └────────────────────────┘  └────────────────────────┘

                        THE ELEMENT HIERARCHY (frozen: stable types)
                        ═══════════════════════════════════════════

                          ┌──────────────────────────────┐
                          │     «interface» Element      │
                          ├──────────────────────────────┤
                          │ + accept(v: Visitor): void   │
                          └─────────▲──────────▲─────────┘
                                    ┆          ┆
                                 ┄┄▲          ┄┄▲
                                   ┆            ┆
              ┌────────────────────┴────┐  ┌────┴────────────────────┐
              │   ConcreteElementA      │  │   ConcreteElementB      │
              ├─────────────────────────┤  ├─────────────────────────┤
              │ - stateA                │  │ - stateB                │
              ├─────────────────────────┤  ├─────────────────────────┤
              │ + accept(v)             │  │ + accept(v)             │
              │     v.visitA(this)  ┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄► Visitor
              │ + operationA()          │  │     v.visitB(this)  ┄┄┄┄┄┄┄► Visitor
              └─────────────────────────┘  └─────────────────────────┘

                        THE STRUCTURE (traverses the object graph)
                        ══════════════════════════════════════════

              ┌─────────────────────────────────────┐
              │         ObjectStructure             │
              ├─────────────────────────────────────┤
              │ - elements: List<Element>           │
              ├─────────────────────────────────────┤
              │ + attach(e: Element) / detach(e)    │
              │ + accept(v: Visitor)                │
              │     for e in elements: e.accept(v)  │
              └──────────────────┬──────────────────┘
                                 │ 1..*
                                 ◇───▶ Element
```

### The two rules the UML encodes

| Rule | Visible in the diagram |
|---|---|
| One `visitXxx` method per element type | `Visitor` has exactly `visitA` + `visitB` — 2 elements = 2 methods |
| One `accept` per element, each calling back its own `visitXxx` | `ConcreteElementA.accept` → `v.visitA(this)` (the dashed crossover arrows) |

---

## ② Realized Version — mapped to this thread's infra example

Same shape, concrete names (from the `Resource` / `ResourceVisitor` code):

```
   ResourceVisitor «interface»                     Resource «interface»
  ┌───────────────────────────┐                   ┌────────────────────────┐
  │ + visitVm(VirtualMachine) │                   │ + accept(v)            │
  │ + visitDb(Database)       │                   └─────────▲──────────────┘
  │ + visitBucket(Bucket)     │                             ┆
  │ + enterGroup(g): boolean  │              ┌──────────────┼───────────────┐
  │ + exitGroup(g)            │              ┆              ┆               ┆
  └────▲─────────▲────────────┘        VirtualMachine  Database     StorageBucket
       ┆         ┆                     + accept(v)      + accept(v)    + accept(v)
   ┄┄▲ ┆      ┄┄▲ ┆                       v.visitVm(this) v.visitDb(this) v.visitBucket(this)
     ┆ ┆         ┆ ┆
┌────┴─┴──────┐ ┌─┴────────────┐        ResourceGroup «composite»
│ Security-   │ │ Cost-        │       ┌──────────────────────────────────┐
│ AuditPass   │ │ Estimator-   │       │ - children: List<Resource>       │
│             │ │ Pass         │       │ + accept(v):                     │
│ - findings  │ │ - monthlyUsd │       │     if (v.enterGroup(this))      │
└─────────────┘ └──────────────┘       │        children.forEach(         │
                                       │            c -> c.accept(v))     │
   (+ PublicAssetPass, EnvFilter,      └──────────────┬───────────────────┘
     FanOutVisitor …)                                 │ 1..* ◇
                                                      ▼
                                                   Resource
```

**Role mapping table:**

| GoF role | Canonical name | Thread example |
|---|---|---|
| Visitor | `Visitor` | `ResourceVisitor` |
| ConcreteVisitor | `ConcreteVisitor1/2` | `SecurityAuditPass`, `CostEstimatorPass`, `PublicAssetPass` |
| Element | `Element` | `Resource` |
| ConcreteElement | `ConcreteElementA/B` | `VirtualMachine`, `Database`, `StorageBucket` |
| ObjectStructure | `ObjectStructure` | `ResourceGroup` (composite; traversal inside `accept`) |

---

## ③ Sequence Diagram — double dispatch (the two hops)

```
  client        ObjectStructure      elementA:ConcreteElementA     v1:ConcreteVisitor1
    │  accept(v1)     │                     │                            │
    ├────────────────►│                     │                            │
    │                 │  e.accept(v)        │                            │
    │                 ├────────────────────►│                            │
    │                 │                     │  v.visitA(this)            │
    │                 │                     ├───────────────────────────►│   ← hop ②
    │                 │                     │      ┌────────────────────┐     (overload,
    │                 │                     │      │ visitA body runs   │      chosen by
    │                 │                     │      │ uses elementA's    │      static type
    │                 │                     │      │ state → state1     │      of `this`)
    │                 │                     │◄─────┴────────────────────┤
    │                 │◄────────────────────┤                            │
    │                 │                                                  │
    │                 │   next element → same dance with visitB …        │
```

- **Hop ①** — `elementA.accept(v)` picked by the **element's runtime type** (virtual call).
- **Hop ②** — `v.visitA(this)` picked by the **static type of `this`** inside that element's own `accept` (overload resolution).
- Net effect: the executed method depends on **both** types — element × visitor.

---

## ④ Object Diagram — runtime snapshot

```
 ObjectStructure
 ├── ConcreteElementA  (stateA = "…")
 ├── ConcreteElementB  (stateB = "…")
 └── ConcreteElementA  (stateA = "…")

 v1: ConcreteVisitor1          v2: ConcreteVisitor2
 └── state1 (accumulating)     └── state2 (accumulating)
        ▲                             ▲
        └──── the SAME traversal feeds BOTH visitors in turn ────┘
```

One walk over the structure; each element hands itself to *each* visitor through its `accept`.

---

## ⑤ Reading Guide — the two axes

```
                          add ANOTHER OPERATION          add ANOTHER ELEMENT TYPE
                          (open for extension ✓)         (must edit EVERY visitor ✗)

   Visitor axis                ConcreteVisitor3  ← new class, nothing else changes
        ▲                              ▲
        ┆ visitA/visitB               ┆ + visitC(...)  ← breaks v1, v2, …
        ┆                             ┆
   ─────┼─────────────────────────────────────────────────────
        ┆                             ┆
        ▼ accept/accept              ┆ + accept(v) → v.visitC(this) ← breaks? no:
   Element axis                 ConcreteElementC       only Visitor interface + all visitors

   FROZEN side = elements       GROWING side = visitors
   (stable domain types)        (analysis, export, audit, metrics …)
```

**One-line summary of the UML:** two parallel hierarchies — a frozen `Element` side whose every class exposes `accept(v)`, and an open `Visitor` side with one `visitXxx` per element type — glued together by the crossover call inside `accept`, which is the double dispatch.

# Visitor Pattern — Code Diagrams

All diagrams below describe **exactly the code from the previous message** — every box maps 1:1 to a class.

**Index:** ① UML class diagram · ② runtime object diagram · ③ sequence diagram · ④ traversal flowchart · ⑤ double dispatch · ⑥ package layers

---

## ① UML Class Diagram

### The two contracts (the double-dispatch hinge)

```
┌──────────────────────────────┐            ┌─────────────────────────────────┐
│    «interface» Resource      │            │   «interface» ResourceVisitor   │
├──────────────────────────────┤            ├─────────────────────────────────┤
│ + accept(v: ResourceVisitor) │── accept ─►│ + visitVm(VirtualMachine)       │
│   body: v.visitXxx(this)     │            │ + visitDb(Database)             │
│                              │            │ + visitBucket(StorageBucket)    │
│                              │            │ + enterGroup(g): boolean=true   │
│                              │            │ + exitGroup(g): void = no-op    │
└──────────────────────────────┘            └─────────────────────────────────┘
```

### Element side — the frozen model

```
┌───────────────────────┐ ┌───────────────────────┐ ┌───────────────────────┐
│    VirtualMachine     │ │        Database       │ │     StorageBucket     │
├───────────────────────┤ ├───────────────────────┤ ├───────────────────────┤
│ + id: String          │ │ + id: String          │ │ + id: String          │
│ + env: String         │ │ + env: String         │ │ + env: String         │
│ + vcpu: int           │ │ + encrypted: boolean  │ │ + publicRead: boolean │
│ + publicIp: boolean   │ │ + gb: double          │ │ + gb: double          │
├───────────────────────┤ ├───────────────────────┤ ├───────────────────────┤
│ + accept(v)           │ │ + accept(v)           │ │ + accept(v)           │
│  → v.visitVm(this)    │ │  → v.visitDb(this)    │ │  → v.visitBucket(this)│
└───────────────────────┘ └───────────────────────┘ └───────────────────────┘

┌─────────────────────────────────────────────┐
│          ResourceGroup  «composite»         │
├─────────────────────────────────────────────┤
│ + id: String                                │
│ + env: String                               │
│ + children: List<Resource>                  │
├─────────────────────────────────────────────┤
│ + accept(v):                                │
│     if (v.enterGroup(this)) {               │
│         children.forEach(c -> c.accept(v)); │
│         v.exitGroup(this);                  │
│     }                                       │
└─────────────────────────────────────────────┘
        │ 1..* children   ◇ composition
        └──────────────────────► Resource
```

### Visitor side — grows freely

```
┌───────────────────────────────────────────┐
│            SecurityAuditPass              │
├───────────────────────────────────────────┤
│ - findings: List<String>                  │
├───────────────────────────────────────────┤
│ + visitVm:     publicIp && env=="prod"    │
│ + visitDb:     !encrypted                 │
│ + visitBucket: publicRead                 │
└───────────────────────────────────────────┘
┌───────────────────────────────────────────┐
│            CostEstimatorPass              │
├───────────────────────────────────────────┤
│ - monthlyUsd: double                      │
├───────────────────────────────────────────┤
│ + visitVm:     monthlyUsd += vcpu * 12.50 │
│ + visitDb:     monthlyUsd += gb  * 0.23   │
│ + visitBucket: monthlyUsd += gb  * 0.023  │
└───────────────────────────────────────────┘
┌───────────────────────────────────────────┐
│             PublicAssetPass               │
├───────────────────────────────────────────┤
│ - count: int                              │
├───────────────────────────────────────────┤
│ + visitVm:     publicIp   → count++       │
│ + visitBucket: publicRead → count++       │
│ + visitDb:     — (skipped)                │
└───────────────────────────────────────────┘
           ▲
           └── all three implement ResourceVisitor
```

### Middleware — the visitor chain (system-level layer)

```
┌───────────────────────────────────────────┐
│           «decorator» EnvFilter           │
├───────────────────────────────────────────┤
│ - env:  String                            │
│ - next: ResourceVisitor                   │
├───────────────────────────────────────────┤
│ + visitXxx(e):     e.env == env ?         │
│        next.visitXxx(e) : (swallow)       │
│ + enterGroup(g):   g.env==null || match?  │
│        next.enterGroup(g) : false         │
│        └ false ⇒ prune whole subtree      │
└───────────────────────────────────────────┘
                  │ delegates to
                  ▼
          ResourceVisitor  next

┌───────────────────────────────────────────┐
│         «composite» FanOutVisitor         │
├───────────────────────────────────────────┤
│ - passes: List<ResourceVisitor>           │
├───────────────────────────────────────────┤
│ + visitXxx(e):    for p in passes:        │
│        p.visitXxx(e)                      │
│ + enterGroup(g):  true if ANY pass is     │
│        true — descend if ≥1 wants in      │
└───────────────────────────────────────────┘
                  │ forwards to ALL
                  ▼
     SecurityAuditPass · CostEstimator · PublicAsset
```

**Relationship summary:**

```
  VirtualMachine · Database · StorageBucket · ResourceGroup ──implement──► Resource
  SecurityAuditPass · CostEstimatorPass · PublicAssetPass ·
    EnvFilter · FanOutVisitor                               ──implement──► ResourceVisitor
  Resource.accept(v) ──double dispatch──► v.visitXxx(this)
```

---

## ② Runtime Object Diagram

```
 WIRING (built once in main):

 ResourceVisitor pipeline = new FanOutVisitor(
      new EnvFilter("prod", securityAudit),     // pass 1 — wrapped
      costEstimator,                            // pass 2
      publicAssetPass);                         // pass 3

 FanOutVisitor
 ├── [1] EnvFilter  env="prod"
 │         └── next ──► SecurityAuditPass   { findings[] }
 ├── [2] CostEstimatorPass                  { monthlyUsd = 0.0 }
 └── [3] PublicAssetPass                    { count = 0 }


 ELEMENT TREE (one snapshot of the cloud inventory):

 ResourceGroup root            env=null
 ├── ResourceGroup acct-prod   env="prod"
 │     ├── VirtualMachine  vm-web-1     vcpu=8  publicIp=true
 │     └── Database         db-orders   encrypted=false  gb=500
 └── ResourceGroup acct-dev    env="dev"
       ├── VirtualMachine  vm-dev-1     vcpu=2  publicIp=false
       └── StorageBucket   bucket-logs  publicRead=false  gb=1200
```

**State after one traversal (`infra.accept(pipeline)`):**

```
 SecurityAuditPass.findings =
     ["HIGH  vm-web-1: prod VM exposed to the internet",
      "CRIT  db-orders: database not encrypted at rest"]
 CostEstimatorPass.monthlyUsd = 100.00 + 115.00 + 25.00 + 27.60 = 267.60
 PublicAssetPass.count        = 1   (vm-web-1 only)

 # note: the dev subtree WAS walked — Cost & Expo saw it —
 # but EnvFilter swallowed every dev event before SecurityAudit heard it
```

---

## ③ Sequence Diagram — one VM event (double dispatch + fan-out)

```
 main            vm-web-1           Pipe:FanOut          Filter:prod        Audit          Cost
  │                  │                  │                    │               │              │
  │  accept(p)       │                  │                    │               │              │
  ├─────────────────►│                  │                    │               │              │
  │                  │  visitVm(this)   │                    │               │              │
  │                  ├─────────────────►│                    │               │              │
  │                  │                  │  visitVm(vm)       │               │              │
  │                  │                  ├───────────────────►│               │              │
  │                  │                  │                    │  env match ✓  │              │
  │                  │                  │                    ├─visitVm(vm)──►│              │
  │                  │                  │                    │               │ findings +=  │
  │                  │                  │                    │               │"HIGH vm-web-1"
  │                  │                  │◄───────────────────┤               │              │
  │                  │                  │                    │               │              │
  │                  │                  │  visitVm(vm)   (fan-out → pass 2)  │              │
  │                  │                  ├───────────────────────────────────────────────────►│
  │                  │                  │       monthlyUsd += 8 × 12.50 = 100.00             │
  │                  │                  │                                                    │
  │                  │                  │  visitVm(vm)   (fan-out → pass 3)                  │
  │                  │                  │       publicIp ✓ → count++                         │
```

## ③b Sequence Diagram — dev subtree (filter swallows, fan-out still walks)

```
 main          Group:acct-dev         Pipe:FanOut        Filter:prod      Cost
  │                  │                     │                  │               │
  │  accept(p)       │                     │                  │               │
  ├─────────────────►│                     │                  │               │
  │                  │  enterGroup(g)      │                  │               │
  │                  ├────────────────────►│                  │               │
  │                  │                     │  enterGroup(g)   │               │
  │                  │                     ├─────────────────►│               │
  │                  │                     │                  │"dev"≠"prod" ✗ │
  │                  │                     │◄─────────────────┤  false        │
  │                  │                     │  Cost: true (default)            │
  │                  │◄────────────────────┤                                  │
  │                  │  ANY=true → descend anyway                             │
  │                  │                                                        │
  │                  │  vm-dev-1.accept(p) → visitVm(this) → FanOut           │
  │                  │                     │  Filter: dev≠prod → SWALLOW     │
  │                  │                     ├────────────────────────────────►│
  │                  │                     │      monthlyUsd += 25.00        │
  │                  │                     │                                 │
  │                  │  (SecurityAudit NEVER receives a dev event)           │
```

> Under `FanOutVisitor`, `enterGroup=false` only suppresses *that pass*; the subtree is pruned entirely only when the filter drives the traversal **alone** (no fan-out) — the `SKIP_SUBTREE` behavior.

---

## ④ Traversal Flowchart

```
                     ┌───────────────────────┐
                     │   node.accept(pipe)   │
                     └───────────┬───────────┘
                                 ▼
                     ┌───────────────────────┐
                     │   which node type?    │ ← dispatch ① (runtime type)
                     └────┬─────────────┬────┘
                Group     │             │    VM · DB · Bucket
                          ▼             ▼
             ┌─────────────────┐   ┌──────────────────────────────┐
             │ enterGroup(g)?  │   │ pipe.visitXxx(node)          │
             └───┬─────────┬───┘   │ ← dispatch ② (overload)      │
          true   │         │ false │   then FanOut → all passes   │
                 ▼         ▼       └──────────────────────────────┘
       ┌──────────────┐   ┌─────────────────┐
       │ children     │   │ PRUNE: subtree  │
       │ .forEach(    │   │ skipped entirely│
       │   c.accept)  │   │ (SKIP_SUBTREE)  │
       │ then         │   └─────────────────┘
       │ exitGroup(g) │
       └──────────────┘
```

**Per-event pipeline flow:**

```
 every visitXxx(event)
        │
        ▼
  ┌─────────────┐   no    ┌─────────────┐
  │ env match?  ├────────►│  swallowed  │  SecurityAudit stays silent
  └──────┬──────┘         └─────────────┘
     yes │
         ▼
  ┌─────────────────────────────────────────┐
  │ FanOut ─┬─► SecurityAuditPass (pass 1)  │
  │         ├─► CostEstimatorPass (pass 2)  │
  │         └─► PublicAssetPass   (pass 3)  │
  └─────────────────────────────────────────┘
```

---

## ⑤ Double Dispatch — the two hops

```
 ① RUNTIME dispatch — "which accept() body runs?"
    chosen by the ELEMENT's runtime type

       vm-web-1.accept(pipeline)  ──►  VirtualMachine.accept()
       db-orders.accept(pipeline) ──►  Database.accept()
                        │
                        ▼
 ② COMPILE-TIME overload — "which visitXxx is invoked?"
    inside its own accept(), 'this' is already statically typed:

       v.visitVm(this)    // 'this' IS a VirtualMachine here
       v.visitDb(this)    // 'this' IS a Database here
                        │
                        ▼
 RESULT: one event = element runtime type × visitor runtime type
         (EnvFilter / FanOut just add more choices on the visitor axis)
```

| Call made | accept() chosen (hop ①) | visitXxx chosen (hop ②) |
|---|---|---|
| `vm-web-1.accept(pipe)` | `VirtualMachine` | `visitVm` |
| `db-orders.accept(pipe)` | `Database` | `visitDb` |
| `bucket-logs.accept(pipe)` | `StorageBucket` | `visitBucket` |
| `acct-prod.accept(pipe)` | `ResourceGroup` | `enterGroup` / `exitGroup` |

---

## ⑥ Package / Layer Diagram (compile-time dependencies)

```
┌──────────────────────────────────────────────────────────────┐
│  app/     ScanOrchestrator — snapshot tree, build pipeline   │
├──────────────────────────────────────────────────────────────┤
│  pass/    SecurityAuditPass · CostEstimatorPass ·            │
│           PublicAssetPass          ← OPEN: add passes freely │
├──────────────────────────────────────────────────────────────┤
│  mid/     EnvFilter · FanOutVisitor   ← compose & steer      │
├──────────────────────────────────────────────────────────────┤
│  model/   Resource · ResourceVisitor · VirtualMachine ·      │
│           Database · StorageBucket · ResourceGroup           │
│                                    ← FROZEN: the stable core │
└──────────────────────────────────────────────────────────────┘
     compile-time dependencies point DOWN only ▼

     add a pass  = 1 new file in pass/           (Open/Closed ✓)
     add a node  = touch model/ + EVERY visitor  (the known cost)
```
