# lld-practice

Hands-on **Low-Level Design** practice for backend developers (Java 17 + Maven).

Each topic has:
- **README.md**: the idea in a few lines, when to use it and an interview tip
- **example/**: runnable code (with a `main()`) showing the concept
- **exercise/**: a realistic problem statement, starter code and `TODO`s. **Solve these yourself.**

## How to run

```bash
mvn compile
java -cp target/classes com.lld.solid.srp.example.Good
```

Or open the project in IntelliJ / VS Code and run any `main()` directly.

## How to practice

1. Read the topic's `README.md`.
2. Run the `example/` code and read the comments.
3. Open the `exercise/`, read the problem statement and complete every `TODO`.
4. Tick the box below when you're done.

---

## Roadmap & progress

### Module 1: SOLID principles → [`solid/`](src/main/java/com/lld/solid)

- [x] [SRP: Single Responsibility Principle](src/main/java/com/lld/solid/srp) (invoices, user registration)
- [x] [OCP: Open/Closed Principle](src/main/java/com/lld/solid/ocp) (discounts, payments)
- [x] [LSP: Liskov Substitution Principle](src/main/java/com/lld/solid/lsp) (refunds, file storage)
- [x] [ISP: Interface Segregation Principle](src/main/java/com/lld/solid/isp) (notifications, repositories)
- [x] [DIP: Dependency Inversion Principle](src/main/java/com/lld/solid/dip) (orders, payment confirmation)

### Module 2: The 8 essential design patterns → [`designpatterns/`](src/main/java/com/lld/designpatterns)

**Creational**
- [ ] [Singleton](src/main/java/com/lld/designpatterns/creational/singleton)
- [ ] [Factory](src/main/java/com/lld/designpatterns/creational/factory)
- [ ] [Builder](src/main/java/com/lld/designpatterns/creational/builder)

**Structural**
- [ ] [Adapter](src/main/java/com/lld/designpatterns/structural/adapter)
- [ ] [Decorator](src/main/java/com/lld/designpatterns/structural/decorator)

**Behavioral**
- [ ] [Strategy](src/main/java/com/lld/designpatterns/behavioral/strategy)
- [ ] [Observer](src/main/java/com/lld/designpatterns/behavioral/observer)
- [ ] [Template Method](src/main/java/com/lld/designpatterns/behavioral/template)

### Module 3: LLD problems (coming next)
