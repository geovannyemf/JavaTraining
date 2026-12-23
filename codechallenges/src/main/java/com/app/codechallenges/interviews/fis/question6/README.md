# Q6 -- Jerarquia de Excepciones en Java

## Pregunta
En Java, las clases Throwable, Error y RuntimeException:
- Error y RuntimeException son descendientes de Throwable? **SI**

---

## El Arbol Completo

```
Throwable  (clase, NO interfaz -- es la raiz de todo)
├── Error                        (problemas del SISTEMA)
│   ├── OutOfMemoryError
│   ├── StackOverflowError
│   └── AssertionError
└── Exception                    (problemas que TU manejas)
    ├── IOException              (checked)
    ├── SQLException             (checked)
    ├── ClassNotFoundException   (checked)
    └── RuntimeException         (unchecked)
        ├── NullPointerException
        ├── ArithmeticException
        ├── ArrayIndexOutOfBoundsException
        ├── ClassCastException
        └── IllegalArgumentException
```

---

## Conceptos Clave

### Throwable
- Es una **clase normal**, no interfaz
- Contiene: `message`, `cause`, `getMessage()`, `printStackTrace()`
- Todo lo que se puede lanzar en Java hereda de aqui

### Error
- Problemas **catastroficos del sistema**
- Los lanza la **JVM automaticamente**
- **No los manejas** con try/catch normalmente
- Ejemplo real: `OutOfMemoryError` cuando llenas la RAM

### Exception (Checked)
- El **compilador te obliga** a poner try/catch
- Problemas con recursos **externos** (archivos, red, base de datos)
- Si no pones try/catch, **el codigo no compila**

### RuntimeException (Unchecked)
- El compilador **NO te obliga** a atraparla
- Errores de **logica en tu propio codigo**
- Algunas las lanza la JVM (ArithmeticException, NullPointerException)
- Otras las lanzas tu con `throw`

---

## Ejemplos por Tipo

| Excepcion | Tipo | Quien la lanza | Cuando |
|-----------|------|----------------|--------|
| `OutOfMemoryError` | Error | JVM | Sin memoria RAM |
| `ArithmeticException` | Unchecked | JVM | Division entre cero |
| `NullPointerException` | Unchecked | JVM | Usar objeto null |
| `IOException` | Checked | Tu | Archivo no existe |
| `StreamingException` (custom) | Unchecked | Tu | Tu logica de negocio |

---

## Como Crear Tu Propia Excepcion

```java
// Unchecked (recomendado para logica de negocio)
public class StreamingException extends RuntimeException {
    public StreamingException(String message) {
        super(message);
    }
}

// Checked (para recursos externos)
public class ConexionException extends Exception {
    public ConexionException(String message) {
        super(message);
    }
}
```

### Como lanzarla:
```java
public void reproducir(String url) {
    if (url == null) {
        throw new StreamingException("URL invalida");  // tu la lanzas
    }
}
```

---

## Regla Para Elegir Que Extender

| Situacion | Extiende |
|-----------|----------|
| Problema de tu logica/negocio | `RuntimeException` (unchecked) |
| Problema con archivo, red, BD | `Exception` (checked) |
| NUNCA | `Error` ni `Throwable` directo |

---

## Dudas Frecuentes

**Q: Unchecked = solo la JVM puede lanzarla?**
No. Unchecked significa que el compilador no te obliga a atraparla.
Tu puedes crear y lanzar unchecked exceptions con `throw`.

**Q: Si extiendo Error o Throwable directamente?**
Compila pero es mala practica. Rompe la semantica establecida.

**Q: Si hago `MyArithmeticException extends Exception`?**
La volviste checked. El compilador te obligara a atraparla donde la uses.
Confuso porque la original es unchecked.

**Q: Como sabe Java lanzar ArithmeticException en 1/0?**
Esta dentro del motor de Java (escrito en C++). La JVM intercepta
la operacion invalida del procesador y hace el `throw` automaticamente.

---

## Respuesta de la Pregunta Original

```
(NetworkError) err = new TimeOutError()  <- VALIDO (cast de hijo a padre)
err = new NetworkError()                 <- VALIDO
err = new TimeOutError()                 <- depende del tipo de `err`
err = new Exception()                    <- INVALIDO si err es NetworkError
```

**Error y RuntimeException son descendientes de Throwable: VERDADERO**
