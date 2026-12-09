# Factory (Creational)

**One line:** Move object creation into one place that returns an interface, so callers never use `new` on concrete classes.

**Problem it solves:** Creation logic (`if type == X new A() else new B()`) gets copied across the
codebase. Callers become coupled to every concrete class and must change whenever a new type is added.

**Real backend use case:** Picking a `NotificationSender` (email, SMS or push) from a user preference,
a `PaymentGateway` from the region, or a file `Parser` (CSV, JSON or XML) from an upload's extension.

**Where Spring uses it:** `BeanFactory` / `ApplicationContext` are factories, since `getBean()` hides
how a bean is built. `FactoryBean<T>` lets you plug in custom creation logic, and `@Bean` methods in
`@Configuration` classes are factory methods. A common Spring idiom is to inject
`Map<String, NotificationSender>` and pick the bean by name, which gives you a factory with no `if/else`.

- `example/FactoryExample.java`: a simple factory for notification senders
- `exercise/PaymentGatewayFactoryExercise.java`: your turn
