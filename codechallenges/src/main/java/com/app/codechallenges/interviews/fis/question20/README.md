# Question 20 — Pass by Value with Integer Wrappers

## Full Question

```java
public class Demo {
    main() {
        new Demo.execute()
    }

    void execute() {
        Integer first = 10;
        Integer second = 20;

        S.O.P("frist=" + first + "second=" + second)
        exchange(first, second)
        S.O.P("frist=" + first + "second=" + second)
    }

    void exchange(Integer a, Integer b) {
        Integer temp = a;
        a = b;
        b = temp;
    }
}
```

Options:
1. first = 10, second=20  first =20  second =20
2. first = 10, second=20  first =20  second =10
3. first = 10, second=20  first =10  second =10
4. first = 10, second=20  first =10  second =20

## Correct Answer: Option 4

Both prints show `first=10 second=20` -- the exchange has NO effect on the caller.

## Why

Java is **always pass-by-value**. When you call `exchange(first, second)`, Java copies the references into `a` and `b`. Inside `exchange`, reassigning `a = b` only moves the local copy -- it never touches the original `first` or `second` variables in `execute`.

### Reference diagram

```
execute scope:
  first  --> [0x10: 10]
  second --> [0x20: 20]

exchange scope (copies of references):
  a --> [0x10: 10]   <-- local copy
  b --> [0x20: 20]   <-- local copy

after a = b:
  a --> [0x20: 20]   <-- only local 'a' changed
  b --> [0x20: 20]

after b = temp (temp was 0x10):
  a --> [0x20: 20]
  b --> [0x10: 10]

execute scope UNCHANGED:
  first  --> [0x10: 10]
  second --> [0x20: 20]
```

## Key Concepts

### 1. Pass-by-value in Java
Java always passes a copy of the value. For objects, the value IS the reference (memory address). You can mutate the object the reference points to, but you cannot make the caller's variable point somewhere else.

### 2. Integer is immutable (like String)
`Integer a = 10; a = 20;` does NOT modify the object at the original address. It creates a new `Integer(20)` object and makes `a` point to it. The old `10` object is untouched.

This applies to ALL wrapper types: `Integer`, `Long`, `Double`, `Float`, `Boolean`, `Character`, `Byte`, `Short`.

### 3. Contrast: mutable objects DO show changes
```java
void addItem(List<String> list) {
    list.add("hello");  // modifies the object in memory
}
List<String> names = new ArrayList<>();
addItem(names);
// names now contains "hello" -- visible in caller
```
Here the reference copy still points to the SAME list object, so mutations are visible. The difference: `list.add()` modifies the object's internal state; `a = b` replaces the local reference.

## Common Pitfall
Thinking that because `Integer` is an object (not a primitive), it behaves differently. It doesn't -- the pass-by-value rule applies the same way. The immutability of `Integer` just means you can't even mutate its internal state.

## Collections Interface Hierarchy (discussed during session)
```
Collection
+-- List    ordered, allows duplicates     (ArrayList, LinkedList)
+-- Set     no duplicates                  (HashSet, TreeSet, LinkedHashSet)
+-- Queue   FIFO processing                (LinkedList, PriorityQueue)
    +-- Deque  double-ended queue          (ArrayDeque, LinkedList)

Map (separate hierarchy, not Collection)
            key->value pairs               (HashMap, TreeMap, LinkedHashMap)
```
