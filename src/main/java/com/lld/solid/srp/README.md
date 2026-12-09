# SRP: Single Responsibility Principle

**One line:** A class should have only one reason to change.

**When to use it:** When a class mixes business logic with persistence, formatting or
notifications. A common sign is a "God service" that calculates, saves and emails all in one place.

**Example here:** An invoice service that calculates totals, saves to the DB *and* sends emails.

**Interview tip:** Don't define SRP as "a class does one thing". Say "one *reason to change*, meaning one
actor or stakeholder". Finance changes the tax rules, the DBA changes storage and marketing
changes the email. Those are three reasons to change, so they belong in three classes.

- `example/Bad.java` ❌ breaks the principle
- `example/Good.java` ✅ follows it
- `exercise/UserRegistrationExercise.java`: your turn
