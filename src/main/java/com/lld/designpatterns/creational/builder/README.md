# Builder (Creational)

**One line:** Build a complex object step by step with readable, named calls, and get an immutable result at the end.

**Problem it solves:** Constructors with many parameters, many of them optional. You get
"telescoping constructors" or calls like `new Order(id, null, null, true, 0, null)`, which are
unreadable and easy to get wrong (two `String`s swapped compile fine).

**Real backend use case:** Building outbound HTTP requests, email messages, search queries with
optional filters, or DTOs and API responses. Lombok's `@Builder` generates this for you on entities and DTOs.

**Where Spring uses it:** `ResponseEntity.ok().header(...).body(...)`, `UriComponentsBuilder`,
`WebClient.builder()`, `RestClient.builder()`, `MockMvcRequestBuilders.get(...)` and
`SpringApplicationBuilder`. In Spring Security, `HttpSecurity` uses a builder-style DSL.

- `example/BuilderExample.java`: an immutable HTTP request built with a builder
- `exercise/ProductSearchQueryExercise.java`: your turn
