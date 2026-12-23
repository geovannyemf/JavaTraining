# 215. Kth Largest Element in an Array

## Problema

Dado un array de enteros `nums` y un entero `k`, retorna el k-esimo elemento mas grande del array.

Es el k-esimo mas grande en orden descendente, no el k-esimo distinto.

**Restriccion:** Resolver en O(n) tiempo promedio.

## Ejemplos

```
Input:  nums = [3,2,1,5,6,4], k = 2
Output: 5

Input:  nums = [3,2,3,1,2,4,5,5,6], k = 4
Output: 4
```

## Enfoques

### 1. Sort (bruta)
Ordenar el array descendentemente y retornar el elemento en indice `k-1`.
- Tiempo: O(n log n)
- Espacio: O(1)

```java
Arrays.sort(nums);
return nums[nums.length - k];
```

### 2. Min-Heap de tamano k (optimo)
Mantener una PriorityQueue de tamano k. El tope siempre es el kth largest.
- Tiempo: O(n log k)
- Espacio: O(k)

```java
PriorityQueue<Integer> heap = new PriorityQueue<>();
for (int num : nums) {
    heap.offer(num);
    if (heap.size() > k) heap.poll();
}
return heap.peek();
```

### 3. QuickSelect (optimo verdadero)
Partition in-place similar a QuickSort. O(n) promedio, O(n^2) peor caso.

## Solucion enviada

```java
public int findKthLargest(int[] nums, int k) {
    PriorityQueue<Integer> pq = new PriorityQueue<>();
    for (int num : nums) pq.offer(num);
    for (int i = 0; i < nums.length - k; i++) pq.poll();
    return pq.peek();
}
```

Tiempo: O(n log n) | Espacio: O(n)

## Solucion optima -- Min-Heap de tamano k

```java
public int findKthLargest(int[] nums, int k) {
    PriorityQueue<Integer> pq = new PriorityQueue<>();
    for (int num : nums) {
        pq.offer(num);
        if (pq.size() > k) pq.poll();
    }
    return pq.peek();
}
```

Tiempo: O(n log k) | Espacio: O(k)

Solo mantiene k elementos en el heap. El tope siempre es el kth largest por construccion.

## Veredicto del entrevistador

```
VERDICT: PASS WITH RESERVATIONS
SCORE:   68/100

STRENGTHS:
- Entendio el problema correctamente
- Identifico PriorityQueue como estructura relevante
- Corrigio bugs propios de forma iterativa (loop boundary, poll vs peek, asList con primitivo)

GAPS:
- No conocia PriorityQueue de entrada
- Primera version tenia 3 bugs simultaneos
- No considero edge cases: array vacio, k=1, k=nums.length
- El problema pide O(n) promedio -- solucion entregada es O(n log n)

COMPLEXITY:
Solucion enviada  -- Time O(n log n) | Space O(n)
Heap de k         -- Time O(n log k) | Space O(k)
QuickSelect       -- Time O(n) avg   | Space O(1)
```
