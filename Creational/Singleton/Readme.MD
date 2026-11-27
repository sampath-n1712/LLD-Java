# Singleton Pattern

The Singleton pattern is a creational design pattern that ensures a class has only one instance and provides a global access point to that instance.

### Example : Think of a centralized application configuration manager. You may want all parts of your application to access the same configuration object rather than create separate instances.

### Other Common Examples : 
- Application-wide configuration.
- A shared metrics registry.
- A feature-flag manager.
- A carefully designed in-memory cache. 

One important distinction for interviews: a Singleton guarantees one instance within its intended scope, such as a particular JVM class loader. It does not automatically guarantee one instance across multiple servers, JVMs, or distributed services.

### How does it work?
A typical Singleton implementation has three characteristics:
1. Private constructor: Prevents other classes from creating instances using new.
2. Private static instance: Stores the single instance belonging to the class.
3. Public static access method: Allows callers to retrieve the shared instance.

Why is it thread-safe? Java initializes a class under JVM-managed synchronization. The static field is initialized as part of class initialization, so multiple threads cannot race to create this instance.

Trade-off: The instance is created when the class is initialized, even if the application never needs it.

### Lazy Initialisation
Sometimes creating an object is expensive, and we want to delay creation until the first request.

```
public class LazySingleton {

    private static LazySingleton instance;

    private LazySingleton() {
    }

    public static LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }
}
```

This implementation is lazy, but it is not thread-safe.

Imagine two threads entering getInstance() simultaneously:
1. Thread A checks instance == null.
2. Thread B checks instance == null.
3. Both create an object.
4. The Singleton guarantee is broken.

#### Fix 1: Synchronized method
```
public static synchronized LazySingleton getInstance() {
    if (instance == null) {
        instance = new LazySingleton();
    }
    return instance;
}
```
This makes initialization thread-safe, but every call acquires the same monitor, even after the instance has been created.

#### Fix 2: Double-checked locking
```

public class LazySingleton {

    private static volatile LazySingleton instance;

    private LazySingleton() {
    }

    public static LazySingleton getInstance() {
        if (instance == null) {
            synchronized (LazySingleton.class) {
                if (instance == null) {
                    instance = new LazySingleton();
                }
            }
        }
        return instance;
    }
}
```
Why does volatile matter? It ensures proper visibility of the initialized reference between threads and prevents the relevant reordering problems that could otherwise expose an incompletely initialized object.

The second null check ensures that once one thread creates the instance, another thread waiting on the lock won't create a duplicate.

This implementation is valid in modern Java, but it is more complex than many applications need.

### Beautiful one : Initialization-on-demand holder
Static inner holder idiom.
```

public class DatabaseConfig {

    private DatabaseConfig() {
    }

    private static class Holder {
        private static final DatabaseConfig INSTANCE =
                new DatabaseConfig();
    }

    public static DatabaseConfig getInstance() {
        return Holder.INSTANCE;
    }
}
```
Why is this elegant?
- Lazy: Holder is initialized only when getInstance() first accesses it.
- Thread-safe: JVM class initialization guarantees safe initialization.
- No synchronized accessor: No explicit locking is needed on each call.
- Simple: It avoids the complexity of double-checked locking.

### Enum Singleton
```
public enum AppRegistry {
    INSTANCE;

    public void register(String name) {
        System.out.println("Registered: " + name);
    }
}
```
And used as,
```
AppRegistry.INSTANCE.register("payments");
```
An enum Singleton provides built-in protection against ordinary serialization-based duplication and reflective construction attacks that affect many ordinary Singleton implementations.

One caveat: no implementation automatically prevents every conceivable duplication mechanism, such as creating a separate class loader or using certain low-level mechanisms.

## Compare the approaches


| Approach                    | Lazy?                  | Thread-safe?       | Recommendation                   |
| --------------------------- | ---------------------- | ------------------ | -------------------------------- |
| Eager initialization        | No                     | Yes                | Simple and reliable              |
| Basic lazy initialization   | Yes                    | No                 | Avoid in concurrent code         |
| Synchronized accessor       | Yes                    | Yes                | Simple, but locks on each call   |
| Double-checked locking      | Yes                    | Yes, with volatile | Know it for interviews           |
| Holder idiom                | Yes                    | Yes                | Excellent general-purpose choice |
| Enum Singleton              | On enum initialization | Yes                | Great when enum semantics fit    |

A Singleton can help when components in one application need to share a common, in-memory object.

However, there are important system design caveats:
- Multiple application instances: Each JVM can have its own Singleton. It does not coordinate state between servers.
- Mutable shared state: A thread-safe Singleton does not automatically make its fields thread-safe.
- Testing: Global state can make tests harder to isolate.
- Dependency injection: In Spring, a singleton-scoped bean is one instance per application context, not necessarily one instance across the whole JVM. This scope is also distinct from the classic GoF pattern.
- Distributed coordination: For shared state across machines, use an appropriate database, cache, or distributed coordination mechanism rather than relying on a Java Singleton.