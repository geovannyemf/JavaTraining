# Question 12 — Java Generics & Wildcards

## Full Question

Which of the following Java declarations is correct?

```
A) List<int> values = new ArrayList<int>()
B) Set<String> names = new Set<>();
C) Map<Long, ? extends CharSequence> data = new HashMap<Long, String>()
D) Queue<Numer> Queue - new LinkedList<Integer>()
E) List<Object> items = new arrayList<super Object>()
```

## Correct Answer: C

```java
Map<Long, ? extends CharSequence> data = new HashMap<Long, String>();
```

`String` implements `CharSequence`, so it satisfies the `? extends CharSequence` upper bound.

---

## Why Each Option is Wrong

| Option | Error |
|--------|-------|
| A | Generics only accept reference types, not primitives. Use `Integer` not `int`. |
| B | `Set` is an interface — cannot instantiate with `new`. Use `new HashSet<>()`. |
| C | **CORRECT** |
| D | `Numer` does not exist (typo). Uses `-` instead of `=`. `Queue<Number>` is not compatible with `LinkedList<Integer>` without wildcard. |
| E | `arrayList` (lowercase) does not exist. `? super` is only valid as a wildcard, not inside `new`. |

---

## Concepts Covered

### 1. Generics only accept reference types
Primitives (`int`, `long`, `double`) are not allowed inside `<>`.
Use their wrapper classes: `Integer`, `Long`, `Double`.

### 2. Interfaces cannot be instantiated
`List`, `Set`, `Map`, `Queue` are interfaces. You must use a concrete class:
- `List` → `ArrayList`, `LinkedList`
- `Set` → `HashSet`, `TreeSet`
- `Map` → `HashMap`, `TreeMap`
- `Queue` → `LinkedList`, `ArrayDeque`

### 3. Wildcards — `? extends` and `? super`

#### `? extends X` (upper bound)
- Accepts X and any subclass of X
- You can READ from the collection
- You CANNOT add elements (compiler blocks it — Java does not know the exact type)

```java
List<? extends Number> list = new ArrayList<Integer>(); // OK
Number n = list.get(0); // OK -- reading
list.add(42);           // COMPILE ERROR -- writing blocked
```

#### `? super X` (lower bound)
- Accepts X and any superclass of X
- You CAN add elements of type X (or subclasses)
- Reading returns Object

```java
List<? super Integer> list = new ArrayList<Number>(); // OK
list.add(42);              // OK -- writing allowed
Object o = list.get(0);   // OK but only as Object
```

### 4. PECS — Producer Extends, Consumer Super
- **Producer** (you read from it) → use `? extends`
- **Consumer** (you write to it) → use `? super`

Real Java example — `Collections.copy`:
```java
public static <T> void copy(List<? super T> dest, List<? extends T> src)
```
`src` produces data (extends), `dest` consumes data (super).

### 5. Bounded Type Parameter `<T extends X>`
Used in class/method **definitions**, not at usage site:

```java
class Box<T extends Animal> {
    T content;
    void set(T item) { } // T is concrete here, add/set allowed
}

Box<Dog> box = new Box<>(); // OK
Box<String> box = new Box<>(); // COMPILE ERROR
```

`<T super X>` does NOT exist in Java — `super` wildcard is only for `?`.

### 6. Why `<T super X>` does not exist
Inside a class defined with `<T super Animal>`, T could be `Object`, `LivingThing`, or `Animal`.
Java cannot generate bytecode without knowing the exact type.
`? super` works in method parameters because Java only needs to guarantee you can add elements — it does not need to build a class around the unknown type.

---

## Wildcard vs Bounded Type Parameter — Summary

| Syntax | Where used | Can read | Can write |
|--------|-----------|----------|-----------|
| `? extends X` | at usage site | yes (as X) | no |
| `? super X` | at usage site | no (only Object) | yes |
| `<T extends X>` | definition | yes (as X) | yes (T is concrete) |

---

## Real-World Examples Developers Use

```java
// Sum any numeric list (? extends)
double sum(List<? extends Number> nums)

// Fill a list with integers (? super)
void fill(List<? super Integer> list)

// Sort with any compatible comparator (? super)
void sort(List<T> list, Comparator<? super T> comparator)

// Generic box restricted to Animals (<T extends>)
class Cage<T extends Animal> { }

// Works with String, StringBuilder, CharBuffer
int length(List<? extends CharSequence> items)
```

---

## Common Pitfalls

- `List<int>` — generics need reference types, use `List<Integer>`
- `new Set<>()` — interfaces cannot be instantiated
- `new ArrayList<? extends Foo>()` — wildcards cannot appear in `new` expressions
- `<T super X>` — does not exist; `super` is wildcard-only
