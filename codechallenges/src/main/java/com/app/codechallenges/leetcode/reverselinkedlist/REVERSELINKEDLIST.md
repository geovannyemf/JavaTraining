# 206. Reverse Linked List

**LeetCode:** https://leetcode.com/problems/reverse-linked-list/
**Dificultad:** Easy
**Patron:** Two Pointers / In-place Reversal

---

## Problema

> Given the head of a singly linked list, reverse the list, and return the reversed list.

**Ejemplos:**
```
Input:  1 -> 2 -> 3 -> 4 -> 5
Output: 5 -> 4 -> 3 -> 2 -> 1

Input:  []
Output: []
```

**Constraints:** 0 <= nodes <= 5000 | -5000 <= val <= 5000

---

## Edge Cases

- Lista vacia (`null`) -> return `null`
- Un solo nodo -> return el mismo nodo

---

## Solucion iterativa (optima)

Tres variables: `reversed` (lista ya invertida), `current` (nodo en proceso), `backup` (siguiente antes de perderlo).

```java
public static Node reverse(Node head) {
    Node reversed = null;
    Node current = head;
    while (current != null) {
        Node backup = current.next;   // 1. guardar siguiente
        current.next = reversed;      // 2. invertir puntero
        reversed = current;           // 3. avanzar reversed
        current = backup;             // 3. avanzar current
    }
    return reversed;
}
```

| | Complejidad |
|---|---|
| Tiempo | O(n) |
| Espacio | O(1) |

## Solucion recursiva

```java
public static Node reverseRecursive(Node head) {
    if (head == null || head.next == null) return head;
    Node newHead = reverseRecursive(head.next);
    head.next.next = head;
    head.next = null;
    return newHead;
}
```

| | Complejidad |
|---|---|
| Tiempo | O(n) |
| Espacio | O(n) -- call stack |

---

## Interviewer Verdict

```
VERDICT: PASS WITH RESERVATIONS | SCORE: 62/100
- Logica iterativa correcta. Edge cases identificados. Complejidad correcta.
- Solicito solucion antes de intentar por cuenta propia.
```

---

## Correr tests

```bash
mvn test -Dtest="ReverseLinkedListTest"
```
