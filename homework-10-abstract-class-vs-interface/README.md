# Homework 10 — Abstract Class vs Interface in Java 8

An **abstract class** lets related classes share state, initialization and behavior.
An **interface** defines a contract that different classes can implement, even if they have different superclasses.

## Key differences

| Feature | Abstract class | Interface in Java 8 |
| --- | --- | --- |
| Declaration | `abstract class Document` | `interface Printable` |
| How a class uses it | `extends Document` | `implements Printable` |
| Inheritance | A class can extend only one class. | A class can implement multiple interfaces. An interface can extend multiple interfaces. |
| Constructors | Can have constructors called by subclasses through `super(...)`. | Cannot declare constructors. |
| Fields | Can store separate values for each object and can have static fields. | Every field is implicitly `public static final` and needs an initializer. No instance fields. |
| Methods without bodies | Abstract methods must be marked `abstract`. An abstract class may have none. | Ordinary methods without bodies are implicitly `public abstract`. |
| Methods with bodies | Can define concrete instance and static methods. | Can define `default` instance methods and `static` methods. Static methods are called through the interface name. |
| Access | Concrete methods can use any access level. Abstract methods cannot be private. | All declared methods are public in Java 8. |
| Direct instantiation | Cannot use `new Document(...)`. | Cannot use `new Printable()`. |

A concrete subclass must provide or inherit implementations of all required abstract methods. When implementing a public interface method, the implementation must be public.

## Example: a printable report

See [Main.java](Main.java). The key declaration is:

```java
class Report extends Document implements Printable, Named
```

- **Document** stores the name of each document. Its constructor initializes the name, and its concrete method `getName()` returns it.
- **Report** calls `super(name)` and implements the abstract method `pageCount()`.
- **Printable** requires `print()` and provides a default method, `printTwice()`, that calls it twice.
- **Named** requires `getName()`. The public method inherited from `Document` already satisfies this contract.

The name belongs to each document, so the abstract class stores it. Printing is a capability that unrelated classes, such as a shipping label, could also implement.

## Run

Open the extracted folder in a terminal with a JDK installed:

```sh
javac Main.java
java Main
```

Expected output:

```text
Java OCA: 3 pages
Java OCA: 3 pages
```
