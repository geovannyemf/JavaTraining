# Q3 - Doubly Linked List Insertion

## Question

A music streaming application stores songs in a doubly linked list.
A cursor is already pointed at the node after which a new song needs to be inserted.
Assume the cursor directly references the insertion location. What is the time complexity?

- O(log2n)
- **O(1)** <- correct
- O(nlog2n)
- O(n)

---

## Why O(1)?

The cursor is already at the exact insertion point. No traversal needed. Only 4 pointer changes regardless of how many songs are in the list.

```
Before: [A] <-> [B] <-> [C]
                ^cursor

Step 1: newNode.prev = cursor        (points to A)
Step 2: newNode.next = cursor.next   (points to B)
Step 3: B.prev = newNode
Step 4: A.next = newNode

After:  [A] <-> [NEW] <-> [B] <-> [C]
```

> Like inserting a page in a book when your finger is already on the right page.

---

## Algorithm Complexity Guide

### How to calculate complexity

Ask yourself: **"how many times do I touch the data as input size (n) grows?"**

```
no loops           -> O(1)
one loop           -> O(n)
loop inside loop   -> O(n^2)
divide in half     -> O(log n)
traverse + divide  -> O(n log n)
```

Speed order:
```
O(1) < O(log n) < O(n) < O(n log n) < O(n^2)
FASTEST                                SLOWEST
```

---

### O(1) - Constant time

One fixed operation. Data size does not matter.

```java
int first = list[0];
```

> Like grabbing the first book from a pile.

---

### O(log n) - Logarithmic time

Each step **cuts the problem in half**. Key question: "does the problem get half as big each iteration?"

```java
int low = 0, high = n - 1;
while (low <= high) {
    int mid = (low + high) / 2;
    if (target == list[mid]) return mid;
    else if (target < list[mid]) high = mid - 1;
    else low = mid + 1;
}
```

n=1000 -> 500 -> 250 -> ... -> 1 = only **10 steps** (log2 1000 ≈ 10)

> Like searching a dictionary: open to the middle, discard half, repeat.

**Real world:**
- Search by ID in a database with index (B-Tree): `SELECT * FROM users WHERE id = 123`
- `git bisect` to find which commit broke something

---

### O(n) - Linear time

Traverse all data once.

```java
for (int i = 0; i < n; i++) {
    System.out.println(list[i]);
}
```

> Like reading every page of a book. 100 pages = 100 reads.

---

### O(n log n) - Linearithmic time

Two things happening: traverse all elements (n) and in each step divide in half (log n).

```java
Collections.sort(list);   // internally TimSort = O(n log n)
Arrays.sort(array);
```

MergeSort example:
```
[8, 3, 5, 1]          <- n=4 elements
[8,3]  [5,1]          <- split (log n times)
[3,8]  [1,5]          <- sort each half
[1, 3, 5, 8]          <- merge traversing all (n)
```

**Real world:**
- Sorting bank transactions by date: `txns.sort(Comparator.comparing(Transaction::getDate))`
- Sorting search results by relevance
- Merging logs from two servers ordered by timestamp

---

### O(n^2) - Quadratic time

Loop inside a loop. For each element, traverse all others.

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        // n * n operations
    }
}
```

> Like comparing every person in a room with everyone else. 10 people = 100 comparisons.

---

### Quick reference for exams

| What you see in the code | Complexity |
|---|---|
| No loops, direct operation | O(1) |
| Only halving, no outer loop | O(log n) |
| One loop traversing everything | O(n) |
| `Arrays.sort()` or `Collections.sort()` | O(n log n) |
| One loop + halving inside | O(n log n) |
| Loop inside loop | O(n^2) |

| Real world situation | Complexity |
|---|---|
| Direct access by index or reference | O(1) |
| Search by ID with DB index | O(log n) |
| `git bisect` | O(log n) |
| Iterate through a full list/array | O(n) |
| `Collections.sort()` / `Arrays.sort()` | O(n log n) |
| Sort a frontend table by column | O(n log n) |
| Bubble sort / compare all vs all | O(n^2) |

---

## Files

| File | Description |
|------|-------------|
| `Q3_LinkedListInsert.java` | Doubly linked list with O(1) `insertAfter` |
| `Q3_LinkedListInsertTest.java` | Tests: insertion, tail update, bidirectional links |

## Run tests

```bash
mvn test -Dtest="Q3_LinkedListInsertTest"
```
