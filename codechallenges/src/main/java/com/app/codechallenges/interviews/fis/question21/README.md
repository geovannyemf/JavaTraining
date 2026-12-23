# Question 21 — Stable Signal

## Full Question

The communication system receives a set of signal patterns recognised by lowercase strings.
A signal is considered **stable** if no adjacent characters in the pattern are the same.
To stabilise the signal, you may replace any character with any lowercase English letter in a single operation.

For each signal pattern, determine the **minimum number of replacements** needed to stabilise it.

**Input:**
- Line 1: integer N (number of patterns)
- Line 2: N space-separated strings

**Output:** N integers separated by spaces.

**Example 1:**
```
Input:  3
        add book break
Output: 1 1 0
```

**Example 2:**
```
Input:  4
        success committee address apple
Output: 2 3 2 1
```

---

## Answer & Explanation

Count the number of **consecutive duplicate character pairs** in each string.
Each such pair requires exactly one replacement to break.

| Word | Pairs | Count |
|------|-------|-------|
| add | d-d | 1 |
| book | o-o | 1 |
| break | (none) | 0 |
| success | c-c, s-s | 2 |
| committee | m-m, t-t, e-e | 3 |
| address | d-d, s-s | 2 |
| apple | p-p | 1 |

---

## Key Insight

You only need **one replacement per pair** — you can always pick a different letter that doesn't conflict with either neighbor. So the answer is simply: count adjacent equal pairs.

Edge case: `"aaa"` has TWO pairs (index 0-1 and 1-2), so it needs 2 replacements → `"aba"`.

---

## Implementations

### Imperative (for loop)
```java
public int countReplacements(String s) {
    int count = 0;
    for (int i = 0; i < s.length() - 1; i++) {
        if (s.charAt(i) == s.charAt(i + 1)) count++;
    }
    return count;
}
```

### Functional (Stream)
```java
public int countReplacementsStream(String s) {
    return (int) IntStream.range(0, s.length() - 1)
            .filter(i -> s.charAt(i) == s.charAt(i + 1))
            .count();
}
```

Both are O(n) time, O(1) space. Use whichever fits the context — the imperative version is more readable; the stream version is more concise.

---

## Concepts

- **String traversal** — iterating over character pairs with index `i` and `i+1`
- **IntStream.range** — generates a range of indices for functional-style processing
- **Greedy thinking** — each pair is independent; fixing one doesn't affect others
