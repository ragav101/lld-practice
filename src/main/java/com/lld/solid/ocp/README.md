# OCP: Open/Closed Principle

**One line:** Software entities should be open for extension and closed for modification.

**When to use it:** When you keep adding `if/else` or `switch` branches every time a new
"type" shows up: a new payment method, discount type, report format or notification channel.

**Example here:** A discount calculator that needs a new `if` for every customer type.

**Interview tip:** Mention that OCP is usually achieved through **polymorphism**: an interface
plus one implementation per variant. In Spring, adding a new `@Component` that implements the
interface is often enough, because Spring can inject all of them as a `List<DiscountPolicy>`
or `Map<String, DiscountPolicy>`.

- `example/Bad.java` ❌ breaks the principle
- `example/Good.java` ✅ follows it
- `exercise/PaymentProcessingExercise.java`: your turn
