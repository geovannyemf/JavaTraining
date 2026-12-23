# Question 4 — Array Basics

## Question

Which of the following statements about arrays is true?

1. Array indexes start from 0
2. Accessing an element outside the index will give a compile error
3. Array variable can store different primitive types
4. Assigning one array variable to another will create a deep copy of the array

**Answer: Option 1**

## Key Concepts

| Concept | Fact |
|---------|------|
| Index origin | Arrays start at index `0` |
| Out of bounds | Throws `ArrayIndexOutOfBoundsException` at **runtime**, not compile time |
| Single type | An `int[]` can only hold `int` values |
| Assignment | Creates a **reference** (shallow copy) — both variables point to the same memory |

## Files

| File | Description |
|------|-------------|
| `Q4_ArrayBasics.java` | Demonstrates each array concept |
| `Q4_ArrayBasicsTest.java` | Unit tests for all four concepts |

## Run Tests

```bash
mvn test -Dtest="Q4_ArrayBasicsTest"
```
