# Question 19 — Functional Interfaces & Method References

## Full Question

Which of the following fails to compile?

1. `Predicate<String> checker = s->s.isEmpty()`
2. `BiFunction<Double Double Double> oper = double::sum`
3. `Function<Integer, String> converter = n->String.valueOf(n)`
4. `Consumer<Integer> action = x->x*2`

## Correct Answer: **Option 2**

## Why Each Option Is Right or Wrong

### Option 1 — COMPILES
```java
Predicate<String> checker = s -> s.isEmpty();
```
- `Predicate<T>` contract: `boolean test(T t)`
- Lambda receives a String, calls `isEmpty()` which returns boolean
- Contract fulfilled perfectly

### Option 2 — DOES NOT COMPILE
```java
BiFunction<Double, Double, Double> oper = double::sum;
```
- `double` (lowercase) is a primitive type — primitives have no methods
- You cannot write `double::sum` as a method reference
- Fix: use `Double::sum` (the wrapper class)
- Root rule: generics only accept reference types (classes), never primitives

### Option 3 — COMPILES
```java
Function<Integer, String> converter = n -> String.valueOf(n);
```
- `Function<T, R>` contract: `R apply(T t)`
- Receives Integer, returns String via `String.valueOf()`
- Contract fulfilled. Equivalent method reference: `String::valueOf`

### Option 4 — COMPILES
```java
Consumer<Integer> action = x -> x*2;
```
- `Consumer<T>` contract: `void accept(T t)`
- `x*2` computes a result but discards it — Java allows this
- The compiler sees it as a valid expression statement, no return required
- No warning, no error

---

## Core Concepts Covered

### What is a Functional Interface?
An interface with **exactly one abstract method**. Can be used with lambdas.
- Annotated with `@FunctionalInterface` (optional but recommended)
- Can have multiple `default` and `static` methods

### Built-in Functional Interfaces

| Interface | Params | Return | Method |
|-----------|--------|--------|--------|
| `Predicate<T>` | 1 | boolean | `test(T t)` |
| `BiPredicate<T,U>` | 2 | boolean | `test(T t, U u)` |
| `Function<T,R>` | 1 | R | `apply(T t)` |
| `BiFunction<T,U,R>` | 2 | R | `apply(T t, U u)` |
| `UnaryOperator<T>` | 1 | T (same type) | `apply(T t)` |
| `BinaryOperator<T>` | 2 | T (same type) | `apply(T t1, T t2)` |
| `Consumer<T>` | 1 | void | `accept(T t)` |
| `BiConsumer<T,U>` | 2 | void | `accept(T t, U u)` |
| `Supplier<T>` | 0 | T | `get()` |
| `Runnable` | 0 | void | `run()` |

### Generic Order Convention
- Last generic = return type (for interfaces that return something)
- `BiFunction<T, U, R>`: T=first param, U=second param, R=return
- NOT a universal rule — each interface defines its own order

### Method References (4 types)

| Type | Syntax | Example |
|------|--------|---------|
| Static method | `Class::method` | `Integer::parseInt` |
| Instance method (specific) | `instance::method` | `System.out::println` |
| Instance method (arbitrary) | `Class::method` | `String::toUpperCase` |
| Constructor | `Class::new` | `ArrayList::new` |

**Key rule:** `double::sum` fails because `double` is primitive — use `Double::sum`

### Primitives vs Wrappers in Generics
Generics only accept reference types:
- `List<int>` — INVALID
- `List<Integer>` — VALID
- `BiFunction<double, double, double>` — INVALID
- `BiFunction<Double, Double, Double>` — VALID

### Lambda Syntax Rules
```java
() -> expr          // 0 params (Runnable, Supplier)
x -> expr           // 1 param (no parentheses needed)
(x, y) -> expr      // 2+ params (parentheses required)
(Type x) -> expr    // explicit type (optional)
```

### FI Structure
```java
@FunctionalInterface
interface MyFI<T, R> {
    R doSomething(T t);      // exactly 1 abstract method (REQUIRED)
    default void extra() {}  // OK: multiple defaults allowed
    static void util() {}    // OK: multiple statics allowed
}
```

### Custom FI with 3+ Parameters
Java only provides up to `BiFunction` (2 params). For more, define your own:
```java
@FunctionalInterface
interface TriFunction<A, B, C, R> {
    R apply(A a, B b, C c);
}
TriFunction<Integer, Integer, Integer, Integer> sum3 = (a, b, c) -> a + b + c;
```

### FI and Streams
Streams use functional interfaces internally:

```java
list.stream()
    .filter(s -> s.length() > 3)      // Predicate<String>
    .map(s -> s.toUpperCase())         // Function<String, String>
    .forEach(s -> System.out.println(s)); // Consumer<String>
```

`filter(Predicate<? super T>)` — receives your lambda, returns a new Stream

### Function Composition
```java
Function<Integer, Integer> times2 = n -> n * 2;
Function<Integer, Integer> plus3  = n -> n + 3;

times2.andThen(plus3).apply(5);  // (5*2)+3 = 13  (times2 first)
times2.compose(plus3).apply(5);  // (5+3)*2 = 16  (plus3 first)
```

### Consumer<Integer> action = x->x*2 — why it compiles
`Consumer` contract requires `void` — no return value.
`x*2` is an expression that evaluates to a value, but since `Consumer` expects void,
Java treats it as a statement whose result is discarded. This is allowed.
Similar to writing: `int z = 5 * 2;` and never using `z`.

---

## Common Pitfalls

1. **Primitive in generics** — `double::sum` fails, use `Double::sum`
2. **Thinking Consumer x->x*2 fails** — it compiles, result is silently discarded
3. **Confusing `()` vs `x ->`** — use `()` when the FI method takes 0 parameters
4. **Naming generics in declaration** — `BiFunction<Double a, Double b, Double c>` is invalid syntax
