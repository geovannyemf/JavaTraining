# Q1 — Minimum Cost to Construct a String

**File:** `LogMessageMinCost1.java`

## Problem

You have an empty string `T`. You may perform these operations any number of times:
- **Add a single character** to the end of T -> costs **4 credits**
- **Copy any suffix** (a substring ending at the current last character of T) and append it -> costs **4 credits**

What is the minimum cost to construct `"codedecode"`?

**Options:** 28 / 24 / 20 / 32

**Correct answer: 24**

---

## Key Concepts

### Built
What you have written so far. You can only copy from what already exists in the built string.

```
Step 1: built = "c"
Step 2: built = "co"
Step 3: built = "cod"
Step 4: built = "code"   <- only this exists at that moment
```

### Greedy
Strategy of taking the best decision at each step without looking ahead.

The question asked at each step:
> "From what I already wrote, can I copy a piece that advances me more than 1 letter?"
> - Yes: copy (4 credits, advance N letters)
> - No: add 1 letter (4 credits, advance 1 letter)

Copying always costs the same regardless of how much you copy, so copying a lot in one shot is cheapest.

---

## Step-by-Step Solution

Target string: `"codedecode"` (10 characters)

```
c o d e d e c o d e
0 1 2 3 4 5 6 7 8 9
```

| Step | i | Built | Action | Cumulative Cost |
|------|---|-------|--------|-----------------|
| 1 | 0 | "" | Write 'c' | 4 |
| 2 | 1 | "c" | Write 'o' | 8 |
| 3 | 2 | "co" | Write 'd' | 12 |
| 4 | 3 | "cod" | Write 'e' | 16 |
| 5 | 4 | "code" | Copy "de" | 20 |
| 6 | 6 | "codede" | Copy "code" | 24 |

**Total: 24 credits**

---

## Summary

```
"code"   4 individual writes  = 16 credits
+ "de"   1 copy               =  4 credits
+ "code" 1 copy               =  4 credits
                                -----------
                                24 credits
```

---

## Code

```java
public static int minCost(String target) {
    int cost = 0;
    int i = 0;

    while (i < target.length()) {
        int bestLen = 0;

        for (int start = 0; start < i; start++) {
            int len = 0;
            // the copied substring must be fully within already-built chars [0..i)
            while (start + len < i
                    && i + len < target.length()
                    && target.charAt(start + len) == target.charAt(i + len)) {
                len++;
            }
            if (len > bestLen) bestLen = len;
        }

        if (bestLen > 1) {
            cost += 4;
            i += bestLen;
        } else {
            cost += 4;
            i += 1;
        }
    }

    return cost;
}
```
