# Builder Pattern

The Builder Pattern is a creational design pattern used to construct complex objects step by step, especially when an object has many optional parameters.  

The Builder Pattern is a creational design pattern that separates object construction from the object's final representation. It is especially useful when a class has multiple optional parameters, because it avoids telescoping constructors and makes object creation readable. In Java, we commonly implement it using a static nested Builder class, fluent methods that return the builder, and a build() method that validates the input and constructs the final object. The resulting object can be immutable, which improves reliability and makes it easier to share safely across threads.

Without builder pattern say there could be several problems to initialise an object with multiple properties, like
- It's hard to remember what each argument means.
- You must pass null for unused optional values.
- Adding more fields makes constructors difficult to maintain.
- Multiple constructors can become confusing.

**Things to note**
- Private Construcor for the object.
- build() validates and creates the object.
- Builder itself is usually mutable while collecting values; the object it creates can be immutable.

**Why not use Constructors?**
Hard to remember parameter order; many optional fields make it worse.

**Why not use setters?**
The object may temporarily be incomplete or invalid. Setters also make immutability harder.

**Benefit**: readable construction, optional fields, validation, and immutable results.

**Is the Builder Pattern automatically thread-safe?**
No. A typical builder is mutable and isn't thread-safe. Avoid sharing one builder across threads without appropriate synchronization. A completed immutable object, however, can be safely shared when properly constructed and safely published.

