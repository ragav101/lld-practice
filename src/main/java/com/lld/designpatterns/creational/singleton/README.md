# Singleton (Creational)

**One line:** Make sure a class has exactly one instance and give a global access point to it.

**Problem it solves:** Some objects are expensive or must be shared, such as config, a connection
pool, a cache or an ID generator. Creating many copies wastes resources or causes inconsistent state.

**Real backend use case:** One `AppConfig` loaded once at startup, one in-memory cache, or one
Snowflake-style ID generator per service instance, so that IDs never collide inside a JVM.

**Where Spring uses it:** Every Spring bean is a **singleton by default** (`@Scope("singleton")`).
This is a "singleton per container", not via a private constructor, which is why you rarely write
the classic pattern by hand in Spring apps. Beans must therefore be **stateless or thread-safe**.

**Interview notes:** Know these ways to write it: eager, lazy with `synchronized`, double-checked
locking (needs `volatile`), the holder idiom and `enum`. The holder idiom and `enum` are the cleanest.

- `example/SingletonExample.java`: the holder idiom plus an enum singleton
- `exercise/IdGeneratorExercise.java`: your turn
