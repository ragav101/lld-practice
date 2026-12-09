# DIP: Dependency Inversion Principle

**One line:** High-level modules should depend on abstractions, not on concrete low-level classes.

**When to use it:** When a service does `new MySqlRepository()` or `new SmtpClient()`
inside itself. That makes the service impossible to unit test and hard to switch providers.

**Example here:** An `OrderService` hard-wired to MySQL and email.

**Interview tip:** Don't confuse the three related terms. **DIP** is the principle (depend
on abstractions). **Dependency Injection** is a technique (pass dependencies in, usually via
the constructor). **IoC containers** like Spring automate DI. Mention that constructor injection
is preferred in Spring because the fields can be `final` and the class is easy to test.

- `example/Bad.java` ❌ breaks the principle
- `example/Good.java` ✅ follows it
- `exercise/NotificationServiceExercise.java`: your turn
