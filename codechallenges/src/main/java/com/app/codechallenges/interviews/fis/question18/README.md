# Question 18 — equals() and hashCode() Contract

## Full Question

Assume `a` and `b` are instances of a Java class that correctly implements both `equals()` and `hashCode()`. Which of the following is true?

```
a) if a.equals(b) returns true then a.hashCode() and b.hashCode() must be equal
b) if a.equals(b) returns true their hashcodes may not be equal
c) if a.equals(b) returns false their hashcode must be different
d) if a.equals(b) returns false it is still possible for both objects to have the same hash code
```

## Correct Answer: **A and D**

### Why each option is right or wrong

| Option | Verdict | Reason |
|--------|---------|--------|
| a) | TRUE | Java contract: equal objects MUST have equal hashCode |
| b) | FALSE | Violates the contract — impossible with a correct implementation |
| c) | FALSE | Unequal objects CAN share the same hashCode (collision) |
| d) | TRUE | Collisions are allowed and unavoidable |

---

## Core Concept: The equals/hashCode Contract

Java defines two rules (the "contract"):

1. **If `a.equals(b)` is `true` => `a.hashCode() == b.hashCode()`** (mandatory)
2. **If `a.hashCode() == b.hashCode()` => `a.equals(b)` may be `true` OR `false`** (collision allowed)

The reverse is NOT guaranteed: same hashCode does not imply equality.

---

## How hashCode() Works Internally

### String formula

Java uses a polynomial rolling hash with prime 31:

```
hash = s[0]*31^(n-1) + s[1]*31^(n-2) + ... + s[n-1]
```

Example with "hi":
```
h = 104, i = 105
hash = 104 * 31 + 105 = 3329
```

### Why 31?
- It is prime (reduces collisions mathematically)
- `31 * x` compiles to `(x << 5) - x` (faster for the CPU)
- Proven in practice across the JDK

### String caches its hash
Strings are immutable, so Java calculates the hash once and stores it. Subsequent calls return the cached value.

### Objects.hash() for multiple fields

```java
@Override
public int hashCode() {
    return Objects.hash(name, age);
}
// Internally: result = 31 * result + field.hashCode()  for each field
```

---

## Collision

A collision is when two DIFFERENT objects produce the SAME hashCode.

Real example in Java:
```java
"Aa".hashCode() == 2112
"BB".hashCode() == 2112  // collision!

"Aa".equals("BB") // false — they are NOT equal
```

Collisions are mathematically inevitable: there are infinite possible objects but only ~4 billion int values.

---

## How HashMap Uses hashCode

### Internal structure

```
HashMap = array of "buckets"

bucket[0]:  null
bucket[1]:  "ana" -> "luis" -> "jose"   (LinkedList or Tree)
bucket[14]: "pedro"
```

### Bucket selection

```java
int bucket = hashCode % capacity;  // capacity default = 16
```

### put() flow

```
1. calculate hashCode(key)
2. find bucket = hashCode % capacity
3. bucket empty? -> store here
4. bucket has elements? -> walk the list/tree
5. find one where equals() is true? -> replace value
6. not found? -> append to end
```

### get() flow

```
1. calculate hashCode(key)
2. jump directly to bucket (O(1))
3. walk list/tree using equals() to find exact match
```

### Why HashMap is O(1) average

It jumps directly to the bucket via the hash — no full scan needed. Collisions within a bucket are resolved by equals().

### LinkedList vs Red-Black Tree

| Elements in bucket | Structure | Complexity |
|--------------------|-----------|------------|
| 1-7 | LinkedList | O(n) |
| 8+ | Red-Black Tree | O(log n) |
| drops back to 6 | LinkedList again | O(n) |

### Rehashing

```
Default capacity: 16 buckets
Load factor:      0.75

When 75% full (12 elements):
-> doubles array to 32 buckets
-> recalculates ALL bucket positions (rehashing)
-> redistributes all entries
```

---

## Red-Black Tree

### Problem with plain LinkedList

1000 collisions in one bucket = 1000 sequential checks = O(n) slow.

### Solution: self-balancing tree

```
        "luis"
       /      \
    "ana"    "pedro"
```

Search becomes O(log n): at each node, go left or right — no full traversal.

### Why "Red-Black"?

A plain tree can degenerate into a list if inserts happen in sorted order:

```
"ana" -> "bob" -> "carlos" -> "david"  (O(n) again)
```

Red-Black Tree enforces balance via coloring rules:
1. Each node is RED or BLACK
2. Root is always BLACK
3. No two consecutive RED nodes
4. Every root-to-leaf path has the same number of BLACK nodes

When a rule is violated, the tree rotates and recolors to restore balance automatically.

---

## Implementing equals() and hashCode() correctly

```java
class Person {
    String name;
    int age;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person other = (Person) o;
        return age == other.age && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);  // combines fields consistently
    }
}
```

### What breaks if you skip hashCode?

```java
// BAD: only overrides equals, not hashCode
Person p1 = new Person("Pedro", 30);
Person p2 = new Person("Pedro", 30);

p1.equals(p2);       // true
p1.hashCode();       // memory address (e.g. 123456)
p2.hashCode();       // different address (e.g. 789012)

Set<Person> set = new HashSet<>();
set.add(p1);
set.contains(p2);    // FALSE! — different bucket, never found
```

---

## Visual Summary

```
equals=true   =>  hashCode MUST be equal        (contract, mandatory)
equals=false  =>  hashCode CAN be equal         (collision, allowed)
equals=false  =>  hashCode CAN be different     (normal case)
hashCode same =>  equals can be true OR false   (collision does not imply equality)
```
