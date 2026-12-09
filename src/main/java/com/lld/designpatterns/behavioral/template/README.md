# Template Method (Behavioral)

**One line:** A base class defines the fixed steps of an algorithm, and subclasses fill in the steps that vary.

**Problem it solves:** Several classes repeat the same workflow (open, read, validate, save,
close) with small differences. The duplicated skeleton drifts apart over time. For example, one
copy forgets validation or the `finally` cleanup. Template Method keeps the skeleton in one place.

**Real backend use case:** Data importers (CSV, JSON, Excel) that share read, parse, validate and
save steps. Other examples are payment flows (validate, authorize, capture, notify), batch jobs,
and report generation (fetch data, format, deliver).

**Where Spring uses it:** The `*Template` classes: **`JdbcTemplate`**, `RestTemplate`,
`TransactionTemplate`, `JmsTemplate` and `KafkaTemplate`. They handle the boilerplate
(connections, exceptions, cleanup) and you supply only the varying part, often as a callback.
`OncePerRequestFilter` (you implement `doFilterInternal`) and `AbstractRoutingDataSource` use
classic subclassing.

**Template Method vs Strategy:** Template Method varies steps through **inheritance** and fixes the
skeleton. Strategy swaps the **whole algorithm** through **composition**.

- `example/TemplateMethodExample.java`: CSV and JSON importers sharing one import pipeline
- `exercise/PaymentFlowExercise.java`: your turn
