# ISP: Interface Segregation Principle

**One line:** Clients should not be forced to depend on methods they do not use.

**When to use it:** When implementations are full of empty methods or `throw new
UnsupportedOperationException()`, or when one "fat" interface keeps growing for unrelated callers.

**Example here:** A `NotificationSender` interface that forces an SMS provider to implement email and push.

**Interview tip:** Contrast ISP with LSP. **ISP is about the client** (don't make me depend on
what I don't call), while **LSP is about the implementation** (don't break the parent's promises).
Spring Data is a good example: `CrudRepository`, `PagingAndSortingRepository` and
`ListCrudRepository` are small interfaces that you combine as needed.

- `example/Bad.java` ❌ breaks the principle
- `example/Good.java` ✅ follows it
- `exercise/ReportRepositoryExercise.java`: your turn
