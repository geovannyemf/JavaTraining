# Question 22 — Factory Pattern

## Question

> Add a Factory Pattern-related code snippet to the program.

No options were given. The task was to implement and understand the 3 Factory variants.

---

## Answer: All 3 Factory variants implemented

### Variant 1 — Simple Factory

A static method with a switch decides what object to create.

```java
class SimpleVehiculoFactory {
    public static Vehiculo crear(String tipo) {
        switch (tipo) {
            case "carro": return new Carro();
            case "moto":  return new Moto();
            default: throw new IllegalArgumentException("tipo desconocido: " + tipo);
        }
    }
}
```

**When to use:** You receive a string/enum and need to return the right object.
**Problem:** Adding a new type requires modifying the factory (violates Open/Closed Principle).
**Real-world examples:** `NumberFormat.getInstance()`, `Calendar.getInstance()`

---

### Variant 2 — Factory Method

An abstract class declares `create()` as abstract. Each subclass decides what to instantiate.

```java
abstract class VehiculoCreator {
    public abstract Vehiculo crear();

    public String entregar() {
        Vehiculo v = crear(); // calls subclass implementation
        return v.encender();
    }
}

class CarroCreator extends VehiculoCreator {
    public Vehiculo crear() { return new Carro(); }
}
```

**When to use:** Each "type" has its own creation logic and the caller picks a Creator class directly.
**Advantage:** Adding a new type = new Creator class, no modification to existing code (Open/Closed).
**Real-world examples:** `EntityManagerFactory.createEntityManager()`, Spring `@Bean` methods

---

### Variant 3 — Abstract Factory

Creates a *family* of related objects together through an interface.

```java
interface TransporteFactory {
    Vehiculo crearVehiculo();
    Seguro crearSeguro();
}

class CarroFactory implements TransporteFactory {
    public Vehiculo crearVehiculo() { return new Carro(); }
    public Seguro crearSeguro()    { return new SeguroAuto(); }
}
```

**When to use:** You need groups of compatible objects (vehicle + insurance must match).
**Real-world examples:** Spring `ApplicationContext` (creates entire bean families), JDBC drivers (Connection + Statement + ResultSet)

---

## Key Differences

| Variant | Who decides what to create | How |
|---------|---------------------------|-----|
| Simple Factory | The factory, via switch/if | Pass a string |
| Factory Method | Each subclass, via override | Pick a Creator class |
| Abstract Factory | Each factory impl, for a family | Pick a Factory impl |

**Analogy:**
- Simple Factory = waiter takes your order and decides which dish
- Factory Method = you go to a pizza place vs a sushi place — the place knows what it makes
- Abstract Factory = catering service delivers food + drinks + decoration as a package

---

## Concepts Covered

- **Creational Design Pattern**: controls how objects are created
- **Open/Closed Principle**: open for extension, closed for modification
- **Dependency Inversion**: depend on interfaces (`Vehiculo`), not concrete classes (`Carro`)
- **Single Responsibility**: creation logic lives in one place

---

## Common Pitfalls

- Using Abstract Factory when Simple Factory is enough (over-engineering)
- Forgetting to throw `IllegalArgumentException` for unknown types in Simple Factory
- Confusing Factory Method (inheritance-based) with Simple Factory (static method)

---

## Session Q&A

**Q: Can repositories or facades use Factory?**
A: Yes — a `RepositoryFactory` can return different repo implementations (JPA, in-memory, etc.) based on config.

**Q: Is Spring ApplicationContext a Factory?**
A: Yes, it's an Abstract Factory — it creates and manages families of beans with their dependencies already wired.

**Q: When NOT to use Factory?**
A: When you only have one type of object and it never changes — just use `new MyClass()`.
