# Observer (Behavioral)

**One line:** When one object (the subject) changes state, every registered listener is notified automatically.

**Problem it solves:** A core service ends up calling many unrelated services directly. For example,
`placeOrder()` calls email, inventory, analytics and loyalty. Every new side effect means editing the
core service, and it becomes coupled to all of them. Observer flips this around: the service only
publishes an event, and interested parties subscribe to it.

**Real backend use case:** Sending an `OrderPlaced` / `UserRegistered` event to email, inventory and
analytics. Across microservices, the same idea scales up to **Kafka, RabbitMQ or SNS/SQS**
pub/sub. Webhooks are another example.

**Where Spring uses it:** `ApplicationEventPublisher.publishEvent(...)` with
`@EventListener` or `ApplicationListener<E>`. `@TransactionalEventListener` fires only after the
transaction commits, and `@Async` makes listeners non-blocking. Spring's own lifecycle events work
the same way (`ContextRefreshedEvent`, `ApplicationReadyEvent`).

- `example/ObserverExample.java`: an order-placed event with several listeners
- `exercise/UserRegistrationEventsExercise.java`: your turn
