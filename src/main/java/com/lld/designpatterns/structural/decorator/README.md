# Decorator (Structural)

**One line:** Add behavior to an object at runtime by wrapping it in another object that has the same interface.

**Problem it solves:** You want optional, combinable features (logging, caching, retry, metrics,
encryption) without a subclass for every combination (`LoggingCachingRetryingClient`...) and
without changing the original class.

**Real backend use case:** Wrapping an outbound API client with logging, retry and caching layers.
Other examples are adding compression or encryption to a storage writer, or decorating a
`PriceCalculator` with tax, coupons and shipping fees. Resilience4j's decorators
(`Decorators.ofSupplier(...).withRetry(...).withCircuitBreaker(...)`) follow this pattern too.

**Where Spring uses it:** `TransactionAwareCacheDecorator` and `TransactionAwareDataSourceProxy`
wrap a cache or data source to add transaction awareness. `HttpServletRequestWrapper` /
`ContentCachingRequestWrapper` add behavior to the request. Spring AOP proxies (`@Transactional`,
`@Cacheable`) work the same way: they wrap your bean and add behavior around each call.

- `example/DecoratorExample.java`: an API client with logging and caching decorators
- `exercise/PriceCalculatorExercise.java`: your turn
