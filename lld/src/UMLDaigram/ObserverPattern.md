# Observer Pattern

**Definition:** Defines a one-to-many relationship — when one object (Subject) changes state, all its dependents (Observers) are notified automatically.

---

## 🎬 Real-World Analogy: YouTube Subscription

- **Channel** = Subject → uploads videos
- **Subscribers** = Observers → get notified when a new video is uploaded
- You can **subscribe/unsubscribe anytime**, and the channel doesn't need to know *who* you are — just that you're a subscriber.

| YouTube Concept | Pattern Concept |
|---|---|
| Channel | Subject (Publisher) |
| Subscriber | Observer |
| Upload video | State change → notifyAll() |
| Subscribe button | register() |
| Unsubscribe | unregister() |

---

## 📊 UML Diagram

```
┌─────────────────────────┐              ┌───────────────────────────┐
│    << interface >>      │              │        << Subject >>      │
│      Subscriber         │              │          Channel          │
├─────────────────────────┤              ├───────────────────────────┤
│ + update(title: String) │◄─────────────│ - subscribers: List       │
└─────────────────────────┘    0..*      ├───────────────────────────┤
            ▲                             │ + subscribe(s)            │
            │                             │ + unsubscribe(s)          │
            │ implements                  │ + uploadVideo(title)      │
    ┌───────┴────────┐                    │ - notifySubscribers()     │
    │      User      │                    └───────────────────────────┘
    ├────────────────┤
    │ - name: String │
    ├────────────────┤
    │ + update(title)│
    └────────────────┘
```

---

## 💻 Java Code

```java
import java.util.*;

// Observer interface
interface Subscriber {
    void update(String videoTitle);
}

// Subject
class Channel {
    private final List<Subscriber> subscribers = new ArrayList<>();

    public void subscribe(Subscriber s) {
        subscribers.add(s);
    }

    public void unsubscribe(Subscriber s) {
        subscribers.remove(s);
    }

    public void uploadVideo(String title) {
        System.out.println("\n📢 Channel uploaded: " + title);
        notifySubscribers(title);
    }

    private void notifySubscribers(String title) {
        for (Subscriber s : subscribers) {
            s.update(title);
        }
    }
}

// Concrete Observer
class User implements Subscriber {
    private final String name;

    public User(String name) {
        this.name = name;
    }

    @Override
    public void update(String videoTitle) {
        System.out.println("🔔 " + name + " got notified: " + videoTitle);
    }
}

// Demo
public class Main {
    public static void main(String[] args) {
        Channel channel = new Channel();

        User alice = new User("Alice");
        User bob = new User("Bob");

        channel.subscribe(alice);
        channel.subscribe(bob);

        channel.uploadVideo("Observer Pattern Explained");

        channel.unsubscribe(bob);   // Bob leaves

        channel.uploadVideo("Strategy Pattern Explained");
    }
}
```

**Output:**
```
📢 Channel uploaded: Observer Pattern Explained
🔔 Alice got notified: Observer Pattern Explained
🔔 Bob got notified: Observer Pattern Explained

📢 Channel uploaded: Strategy Pattern Explained
🔔 Alice got notified: Strategy Pattern Explained
```

---

## 🔑 Key Interview Points

1. **Loose Coupling** — `Channel` doesn't know it's notifying `User` objects, only `Subscriber` implementations.
2. **Open/Closed Principle** — you can add new observer types (e.g., `EmailSubscriber`) without changing `Channel`.
3. **Where it's used in real life:** GUI event listeners, Spring Application Events, Kafka/RabbitMQ (pub-sub), MVC architecture (Model notifies View).

Want me to show the same example with **Java's built-in** `PropertyChangeListener`, or extend this to a **thread-safe version**?