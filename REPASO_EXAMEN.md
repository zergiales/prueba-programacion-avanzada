# 📘 REPASO TEÓRICO — Programación Avanzada (UNIR)

> Conceptos clave para el examen. Estructura: **4 preguntas de 2,5 pts** →
> (1) Situación/diseño POO · (2) Reconocer errores Swing · (3) Completar concurrencia · (4) Pruebas/SOLID.
> Las *frases en cursiva* son las que conviene soltar al corrector porque dan puntos.

---

## 🧱 BLOQUE 1 — Programación Orientada a Objetos (POO)

### Los 4 pilares
| Pilar | Definición corta | Para qué sirve |
|-------|------------------|----------------|
| **Abstracción** | Modelar lo esencial, ocultar lo irrelevante | Centrarse en *qué* hace, no en *cómo* |
| **Encapsulamiento** | Ocultar el estado interno; acceso por métodos | Proteger datos (`private` + getters/setters) |
| **Herencia** | Una clase reutiliza atributos/métodos de otra | Reutilización de código (`extends`) |
| **Polimorfismo** | Un mismo método se comporta distinto según el objeto | Tratar distintos tipos de forma uniforme |

> *"La POO promueve bajo acoplamiento y alta cohesión."* (literal de los apuntes)

### Herencia vs Interfaz vs Clase abstracta ⭐ (esto cae seguro)
| | Palabra clave | Qué es | Flecha UML | ¿Código? |
|---|---|---|---|---|
| **Herencia** | `extends` | "es un / hereda de" | línea **continua** + ▷ punta hueca | sí (hereda implementación) |
| **Interfaz** | `implements` | contrato ("sabe hacer") | línea **discontinua** + ▷ punta hueca | solo firmas (Java 8+: `default`) |
| **Clase abstracta** | `abstract` + `extends` | base parcial común | línea **continua** + ▷ | mezcla métodos abstractos y concretos |

**¿Cuándo usar cada una?**
- **Interfaz** → tipos sin relación jerárquica que comparten un comportamiento (`Procesable`, `Bonificable`). Permite "herencia múltiple de tipo".
- **Clase abstracta** → hay **código común que reutilizar** (atributos como `destinatario`, `asunto`) + algún método `abstract` que cada hijo implementa (`Notificacion.enviar()`).
- **Herencia** → relación clara "es un" con reutilización (`EmpleadoFijo` **es un** `Empleado`).

### Polimorfismo — conceptos finos
- **Ligadura dinámica (dynamic binding):** en ejecución se decide qué versión del método se ejecuta según el objeto real, no el tipo de la variable.
- **Sobrescritura (override):** mismo nombre y firma en la subclase. `@Override`.
- **Sobrecarga (overload):** mismo nombre, distintos parámetros (esto es polimorfismo estático).
- *Ejemplo:* `List<Procesable> l = ...; for (Procesable p : l) p.procesar();` → cada uno ejecuta SU versión.

### Ventajas (frases para puntuar — regla "Des-Poli-Exten-Contrato")
1. **Bajo acoplamiento** — dependo del contrato, no de clases concretas.
2. **Polimorfismo** — trato todos por igual (`List<Tipo>`), cada uno se comporta a su manera.
3. **Extensibilidad** (principio Abierto/Cerrado) — añadir un tipo nuevo NO obliga a tocar lo existente.
4. **Reutilización y mantenibilidad** — el contrato/base obliga a implementar lo necesario.

### Relaciones entre clases (UML)
| Relación | Semántica | Símbolo UML |
|----------|-----------|-------------|
| **Asociación** | "usa / conoce a" | línea simple (→ si unidireccional) |
| **Agregación** | "tiene un" (parte independiente) | rombo **hueco** ◇ |
| **Composición** | "es parte de" (parte muere con el todo) | rombo **relleno** ◆ |
| **Herencia** | "es un" | ▷ punta hueca, línea continua |
| **Realización** | "implementa" | ▷ punta hueca, línea discontinua |
- **Cardinalidad:** `1`, `0..1`, `0..*` (=`*`), `1..*`.

### Excepciones (Tema 4)
- **Excepción:** evento durante la ejecución que interrumpe el flujo normal.
- **Checked** (`IOException`, `FileNotFoundException`): el compilador **obliga** a `try-catch` o `throws`.
- **Unchecked** (`NullPointerException`, `ArithmeticException`, `IllegalArgumentException`): no obligatorias; *mejor prevenir con validaciones que capturar*.
- Estructura: `try { } catch (Tipo e) { } finally { }`. `throw` lanza, `throws` declara.
- `e.getMessage()`, `e.printStackTrace()`.

---

## 🖼️ BLOQUE 2 — Interfaces Gráficas (Swing)

### Componentes básicos
- `JFrame` = ventana principal · `JButton`, `JLabel`, `JTextField`, `JPanel` = componentes.
- **Orden CORRECTO de una ventana** (de tu ejemplo MVC):
  1. `frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);`
  2. añadir componentes + layout
  3. `frame.pack();` o `frame.setSize(w, h);`
  4. **`frame.setVisible(true);` SIEMPRE LA ÚLTIMA**

### Eventos (modelo de delegación)
- Un evento (clic) lo gestiona un **listener**: `boton.addActionListener(e -> {...});`
- `ActionListener` es una **interfaz funcional** → se puede usar lambda.
- *"Los eventos los maneja Java, no el sistema operativo; el aspecto es igual en todas las plataformas."*
- **EDT (Event Dispatch Thread):** Swing **no es thread-safe**; la GUI debe construirse en el EDT con `SwingUtilities.invokeLater(() -> {...});`

### Layouts (gestores de disposición)
| Layout | Cómo coloca |
|--------|-------------|
| `FlowLayout` | en fila, de izquierda a derecha |
| `BorderLayout` | 5 zonas: `NORTH, SOUTH, EAST, WEST, CENTER` |
| `GridLayout` | rejilla de filas × columnas |
- ⚠️ Es `BorderLayout.CENTER` (inglés, **no** `CENTRE`).

### Errores típicos de Swing (los que piden corregir)
1. Falta `;` al final de una línea.
2. `addActionListener` mal escrito (p. ej. `addActionEvent` ❌).
3. `public void main` en vez de `public static void main`.
4. `setVisible` antes de configurar / `setVisible = true` (es un **método**: `setVisible(true)`).
5. Constante de layout mal (`CENTRE` → `CENTER`).
6. `new BorderLayout` sin paréntesis → `new BorderLayout()`.

### Patrón MVC
- **Modelo** = datos y lógica · **Vista** = interfaz (lo que ve el usuario) · **Controlador** = conecta vista y modelo, gestiona eventos.
- Ventaja: separación de responsabilidades → mantenible y testeable.

---

## 🧵 BLOQUE 3 — Concurrencia (Hilos)

### Conceptos base
- **Proceso** = programa en ejecución (memoria propia). **Hilo (thread)** = tarea dentro de un proceso (comparten memoria).
- Crear hilos en Java:
  - Extender `Thread` y sobrescribir `run()`.
  - **Implementar `Runnable`** (preferido: *más desacoplado y reutilizable*) → `new Thread(runnable)`.
- `start()` arranca el hilo (NO llames a `run()` directamente). `join()` = el hilo actual **espera** a que el otro termine.

### Problemas de concurrencia (vocabulario que puntúa)
- **Condición de carrera (race condition):** dos hilos modifican un recurso compartido sin sincronizar → resultado impredecible/corrupto.
- **`contador++` NO es atómico:** son 3 pasos (leer → modificar → escribir); por eso se pierden incrementos.
- **Sección crítica:** zona de código que solo un hilo debe ejecutar a la vez.
- **Deadlock (interbloqueo):** dos hilos se esperan mutuamente para siempre.
- **Starvation (inanición):** un hilo nunca consigue el recurso.
- **Monitor:** estructura que encapsula un recurso y ofrece acceso sincronizado.

### Mecanismos de sincronización (los 3 que caen)
**1) Método sincronizado**
```java
public synchronized void incrementar() { contador++; }
```
**2) Bloque `synchronized`** (más fino: bloqueas solo lo necesario)
```java
private final Object lock = new Object();      // si el dato es static, el lock también static
public void incrementar() {
    synchronized (lock) { contador++; }
}
```
**3) `ReentrantLock`** (control explícito → SIEMPRE liberar en `finally`)
```java
import java.util.concurrent.locks.ReentrantLock;
private final ReentrantLock lock = new ReentrantLock();
public void incrementar() {
    lock.lock();
    try { contador++; }
    finally { lock.unlock(); }   // ⚠️ el unlock va en finally
}
```

### Esqueleto típico "2 hilos suman a 2000"
```java
Runnable tarea = () -> { for (int i = 0; i < 1000; i++) incrementar(); };
Thread t1 = new Thread(tarea), t2 = new Thread(tarea);
t1.start(); t2.start();
t1.join();  t2.join();   // sin join, imprimiría 0
System.out.println(contador); // 2000
```
- **IPC / paso de mensajes:** alternativa a memoria compartida → `BlockingQueue` (productor-consumidor).

---

## ✅ BLOQUE 4 — Pruebas Unitarias y Calidad

### Caja Blanca vs Caja Negra ⭐
| | **Caja BLANCA** (estructural) | **Caja NEGRA** (funcional) |
|---|---|---|
| Mira el código | **Sí**, caminos internos | **No**, solo entrada/salida |
| Se basa en | Estructura/lógica | Especificación/requisitos |
| Técnicas | Camino básico, **complejidad ciclomática**, decisiones, bucles | **Partición equivalente**, **valores límite (AVL)** |
| Objetivo | Cubrir todos los caminos | Validar el comportamiento esperado |
> *"No son excluyentes; se combinan."*

### Cobertura y complejidad
- **Complejidad ciclomática** = nº de caminos independientes ≈ (nº de decisiones `if/while/for/&&/||`) + 1.
  - 1 `if` → complejidad 2 → mínimo **2 pruebas** (rama verdadera y falsa).
- **Cobertura de sentencias** (cada línea) ⊂ **cobertura de decisiones** (cada rama T/F).
- **Camino básico:** garantizar que se ejecuta cada camino independiente.

### Técnicas de caja negra
- **Partición de equivalencia:** agrupar entradas que se tratan igual y probar 1 de cada grupo (positivos, negativos, cero...).
- **Análisis de valores límite (AVL):** probar los bordes (0, máximo, mínimo, ±1).

### JUnit 5 (esqueleto)
```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {
    @Test
    void dividirNormal() {
        assertEquals(2, new Calculadora().dividir(10, 5));
    }
    @Test
    void dividirPorCero() {
        assertThrows(IllegalArgumentException.class,
                     () -> new Calculadora().dividir(10, 0));
    }
}
```
- Asserts: `assertEquals`, `assertTrue/False`, `assertNull`, `assertThrows`, `assertNotNull`.
- Anotaciones: `@Test`, `@BeforeEach`, `@AfterEach`, `@DisplayName`, `@Disabled`.

### SOLID (cae en Modelo D y a veces en pruebas)
| Letra | Principio | Idea en una frase |
|-------|-----------|-------------------|
| **S** | Single Responsibility | Una clase, **una sola razón para cambiar** |
| **O** | Open/Closed | Abierta a extensión, cerrada a modificación |
| **L** | Liskov | Una subclase debe poder **sustituir** a su clase base sin romper nada |
| **I** | Interface Segregation | Interfaces pequeñas y específicas, no una gigante |
| **D** | Dependency Inversion | Depender de **abstracciones**, no de implementaciones |

**Ejemplo SRP (refactor típico):** una clase `Reporte` que *genera* + *imprime* + *guarda en disco* viola SRP →
sepárala en `GeneradorReporte`, `ImpresoraReporte`, `RepositorioReporte`.

---

## 🎯 CHULETA EXPRESS (lo mínimo que NO puedes fallar)

1. **Interfaz** = `implements` + línea **discontinua** ▷. **Herencia** = `extends` + línea **continua** ▷.
2. **Swing:** `setVisible(true)` **al final**; GUI en `SwingUtilities.invokeLater`; `BorderLayout.CENTER` (no CENTRE).
3. **Concurrencia:** `contador++` no es atómico → `synchronized`/`ReentrantLock`; `unlock()` en `finally`; `join()` para esperar.
4. **Pruebas:** Blanca = mira código/caminos/ciclomática; Negra = especificación/partición/límites. 1 `if` → 2 caminos.
5. **SOLID-S:** una clase = una responsabilidad.
6. **Excepciones:** Checked = obliga `try/catch`; Unchecked = prevenir con validación.

> 💪 Si dominas estos 6 puntos + los 4 ejercicios resueltos del Modelo B, apruebas cualquier modelo (A, B, C/D comparten esqueleto).
