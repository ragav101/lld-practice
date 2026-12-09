# Strategy (Behavioral)

**One line:** Define a family of interchangeable algorithms behind one interface and choose one at runtime.

**Problem it solves:** A method full of `if/else` or `switch` that picks *how* to do something
(calculate shipping, retry, hash a password, rate-limit). Strategy pulls each variant into its own
class, so you can add, swap and test variants independently. This is OCP in action.

**Real backend use case:** Shipping cost by delivery type, pricing or discount rules, retry/backoff
policies for calls between microservices, rate-limiting algorithms (token bucket or sliding window),
or choosing a payment method at checkout.

**Where Spring uses it:** `PasswordEncoder` (BCrypt, Argon2, ...), `AuthenticationProvider` in
Spring Security, `PlatformTransactionManager` (JPA, JDBC, JTA), `ResourceLoader` / `Resource`,
`HttpMessageConverter`, and `CacheManager` implementations. You choose the strategy by
choosing which bean to register.

**Strategy vs Factory:** a Factory decides *which object to create*. A Strategy is *the
behavior you plug in*. They are often used together: a factory returns the right strategy.

- `example/StrategyExample.java`: shipping cost strategies
- `exercise/RetryPolicyExercise.java`: your turn
