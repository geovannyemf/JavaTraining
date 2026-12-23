# 217. Contains Duplicate

## Problema

Given an integer array `nums`, return `true` if any value appears at least twice,
and `false` if every element is distinct.

## Ejemplos

| Input | Output |
|-------|--------|
| [1,2,3,1] | true |
| [1,2,3,4] | false |
| [1,1,1,3,3,4,3,2,4,2] | true |

## Edge cases

- Array vacio -> false
- Un solo elemento -> false

## Approaches

| Approach | Time | Space | Notas |
|----------|------|-------|-------|
| Brute force (doble for) | O(n^2) | O(1) | Nunca usar en produccion |
| HashSet (.contains + .add) | O(n) | O(n) | Solucion principal |
| HashSet (.add retorna bool) | O(n) | O(n) | Mas idiomatico, una sola op por iteracion |
| Sorting + comparar adyacentes | O(n log n) | O(1) | Modifica el array; util si espacio es critico |
| Streams (.distinct().count()) | O(n) | O(n) | Legible, no mas eficiente; alternativa valida en entrevista |

## Solucion optima (HashSet)

```java
public boolean containsDuplicate(int[] nums) {
    Set<Integer> seen = new HashSet<>();
    for (int n : nums) {
        if (!seen.add(n)) return true;
    }
    return false;
}
```
`Set.add()` retorna `false` si el elemento ya existia -- una sola operacion por iteracion.

## Alternativa: Sorting

```java
public boolean containsDuplicate(int[] nums) {
    Arrays.sort(nums);
    for (int i = 1; i < nums.length; i++) {
        if (nums[i] == nums[i - 1]) return true;
    }
    return false;
}
```
Ventaja: O(1) espacio. Desventaja: O(n log n) tiempo y modifica el array original.

## Alternativa: Streams

```java
public boolean containsDuplicate(int[] nums) {
    return Arrays.stream(nums).distinct().count() < nums.length;
}
```

## Casos reales

- **Login/sesiones**: detectar si un usuario ya tiene sesion activa
- **Validacion de formularios**: emails duplicados al registrar usuarios en batch
- **Procesamiento de eventos**: deduplicar mensajes en colas (Kafka, SQS)
- **Base de datos**: detectar PKs repetidas antes de un bulk insert

## Resultado entrevista

- VERDICT: PASS
- SCORE: 82/100
- GAP principal: raw type `HashSet` sin genericos -- usar `HashSet<Integer>`
