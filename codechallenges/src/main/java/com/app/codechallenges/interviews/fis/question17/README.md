# Question 17 — TreeSet Iteration Order

## Full Question

```java
Set<Integer> values = new TreeSet<>(Arrays.asList(8, 3, 15, 1));
```

What is the output when iterating and printing `values`?

1) 13815
2) 31158
3) 18153
4) 83115
5) 38115
6) compile-time error

**Correct answer: 1) 13815**

---

## Why Option 1 is correct

TreeSet stores elements in natural ascending order (Red-Black Tree internally).
Input: [8, 3, 15, 1] → sorted: [1, 3, 8, 15] → concatenated: "13815"

Note: 15 is two digits, so the result is "1" + "3" + "8" + "15" = "13815", not "1381" + "5".

### Why other options are wrong

| Option | Value | Reason |
|--------|-------|--------|
| 2) 31158 | descending | TreeSet is ascending |
| 3) 18153 | wrong order | no logical sort |
| 4) 83115 | insertion order | that's what a LinkedHashSet would do |
| 5) 38115 | wrong order | no logical sort |
| 6) compile error | — | code is valid |

---

## TreeSet Internals

### Data structure: Red-Black Tree

Each node contains:
- value
- color (RED or BLACK)
- left child, right child, parent pointers

Red-Black Tree rules:
1. Root is always BLACK
2. No two consecutive RED nodes
3. Every path from root to leaf has the same number of BLACK nodes

These rules guarantee the tree stays balanced → O(log n) for all operations.

### Insertion example: [8, 3, 15, 1]

```
After all insertions (balanced):
        8
       / \
      3   15
     /
    1
```

In-order traversal (left → root → right): 1, 3, 8, 15

### Time complexity

| Operation | Cost |
|-----------|------|
| add       | O(log n) |
| contains  | O(log n) |
| remove    | O(log n) |
| iteration | O(n) |

---

## TreeSet vs Other Collections

| Class | Internal Structure | Order |
|-------|-------------------|-------|
| TreeSet | Red-Black Tree | Natural / Comparator |
| HashSet | Hash table | No guaranteed order |
| LinkedHashSet | Hash + linked list | Insertion order |
| PriorityQueue | Binary heap | Min/max priority |
| TreeMap | Red-Black Tree | Keys sorted |

---

## Key facts for interviews

- TreeSet does NOT allow null (throws NullPointerException)
- Elements must implement Comparable, or you must provide a Comparator
- TreeSet implements NavigableSet: supports `first()`, `last()`, `headSet()`, `tailSet()`, `subSet()`
- PriorityQueue uses a heap (not a tree), does not iterate in sorted order
