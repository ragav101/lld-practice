# LSP: Liskov Substitution Principle

**One line:** A subclass must be usable anywhere its parent is expected without breaking the program.

**When to use it:** When a subclass throws `UnsupportedOperationException`, ignores a method,
or needs `instanceof` checks in calling code. Those are signs that the inheritance is wrong.

**Example here:** A `GiftCardPayment` that extends `Payment` but can't be refunded.

**Interview tip:** Describe LSP in terms of **contracts**. A subclass must not strengthen
preconditions (accept less), weaken postconditions (promise less) or throw new exceptions.
The fix is usually to split the abstraction into smaller interfaces or to use composition
instead of inheritance.

- `example/Bad.java` ❌ breaks the principle
- `example/Good.java` ✅ follows it
- `exercise/FileStorageExercise.java`: your turn
