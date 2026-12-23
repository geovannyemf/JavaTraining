# Two Sum — LeetCode #1

## Problema

Dado un array de enteros `nums` y un entero `target`, retorna los **indices** de los dos numeros que suman `target`.

Puedes asumir que cada entrada tiene **exactamente una solucion**, y no puedes usar el mismo elemento dos veces.

El resultado puede retornarse en cualquier orden.

## Ejemplos

| Input | Output |
|-------|--------|
| `nums = [2,7,11,15], target = 9` | `[0,1]` (porque nums[0] + nums[1] == 9) |
| `nums = [3,2,4], target = 6` | `[1,2]` |
| `nums = [3,3], target = 6` | `[0,1]` |

## Restricciones

- `2 <= nums.length <= 10^4`
- `-10^9 <= nums[i] <= 10^9`
- `-10^9 <= target <= 10^9`
- Solo existe **una respuesta valida**

## Enfoque optimo

Usar un `HashMap` para registrar cada numero y su indice mientras se itera.
Para cada elemento, calcular el complemento `target - nums[i]` y verificar si ya esta en el mapa.

**Complejidad:** O(n) tiempo, O(n) espacio.

## Enlace

https://leetcode.com/problems/two-sum/description/

---

## Solucion optima

```java
public int[] twoSum(int[] nums, int target) {
    Map<Integer, Integer> map = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
        int complement = target - nums[i];
        if (map.containsKey(complement)) {
            return new int[]{map.get(complement), i};
        }
        map.put(nums[i], i);
    }
    return new int[]{};
}
```

**Por que funciona:** en cada paso se calcula el complemento `target - nums[i]` y se busca en el mapa antes de insertar. Si ya existe, se retornan ambos indices. Si no, se registra el valor actual con su indice.

**Por que buscar antes de insertar:** evita usar el mismo elemento dos veces (ej: `[3,3], target=6`).

---

## Sesion de mentoria — Veredicto

| Criterio | Evaluacion |
|----------|-----------|
| Comprension del problema | Solida. Identifico la restriccion de solucion unica y el significado de retornar indices |
| Enfoque y razonamiento | Describio correctamente la logica de HashMap antes de codear |
| Calidad de codigo | Buena. Corrigio el bug de valores vs indices sin ayuda directa |
| Correctitud | Correcta en la version final |
| Analisis de complejidad | O(n) tiempo / O(n) espacio -- correcto |

**VERDICT: PASS — Score 82/100**

**Fortalezas:** llego a la solucion optima por razonamiento propio; entendio el orden buscar-luego-insertar.

**Gaps:** la primera implementacion entregada fue O(n^2) sin comunicarlo verbalmente; variable `complement` declarada fuera del loop innecesariamente; uso de `HashMap<>` concreto en lugar de interfaz `Map<>`.

**Racional:** demostraria capacidad analitica real, pero en entrevista debe verbalizar el razonamiento desde el inicio, no solo al final.
