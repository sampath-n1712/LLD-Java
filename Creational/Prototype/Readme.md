# Prototype Pattern

Prototype is a creational design pattern that creates new objects by copying an existing object (the prototype), rather than constructing each object from scratch.

Imagine your application creates hundreds of similar report configurations. Each configuration has a template name, formatting options, and default settings.

Instead of initializing every field repeatedly, you can create one configured object and clone it whenever needed.

- Cloneable is a marker interface. It tells Object.clone() that cloning is permitted.
- super.clone() creates a field-by-field copy of the current object.
- The returned object is a different instance from the original.
- String is immutable and int is a primitive, so shallow copying is sufficient for the fields in this example.

A deep copy duplicates the relevant mutable objects as well as the top-level object. How deeply you copy depends on the object graph and which objects need independent ownership.

**When should you use Prototype?  
Use it when:**
- Creating an object from scratch is expensive.
- You need many objects with similar initial configurations.
- The object has numerous fields that would otherwise require repeated setup.
- You want to create copies without coupling the client to the concrete object's construction process.

How do we make Prototype safe for concurrent use?
- Deep-copy mutable fields
- Make the prototype immutable
- Synchronize access to the prototype

__Using Copy constructor__
```
class Report {
    private final List<String> columns;

    Report(List<String> columns) {
        this.columns = new ArrayList<>(columns);
    }

    Report(Report source) {
        this.columns = new ArrayList<>(source.columns);
    }
}
```
__Using copy method__
```
class Report {
    private final List<String> columns;

    Report(List<String> columns) {
        this.columns = List.copyOf(columns);
    }

    Report copy() {
        return new Report(columns);
    }

    List<String> getColumns() {
        return columns;
    }
}
```
