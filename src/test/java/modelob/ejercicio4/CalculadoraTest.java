package modelob.ejercicio4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias del método dividir(a, b).
 *
 * Clasificación:
 *  - CAJA NEGRA: se eligen los casos según la ESPECIFICACIÓN (qué hace el método),
 *    sin mirar el código. Usamos partición equivalente y valores límite.
 *  - CAJA BLANCA: se eligen según los CAMINOS internos del código.
 *    El método tiene un 'if (b == 0)', por lo que hay 2 caminos:
 *       Camino 1: b == 0  (decisión verdadera -> lanza excepción)
 *       Camino 2: b != 0  (decisión falsa     -> devuelve a / b)
 *    Complejidad ciclomática = 2  ->  mínimo 2 pruebas para cubrir ambos.
 */
class CalculadoraTest {

    private final Calculadora calc = new Calculadora();

    // CAJA NEGRA - divisor positivo (partición "normal"). Cubre Camino 2 (b != 0).
    @Test
    void dividirNumerosPositivos() {
        assertEquals(2, calc.dividir(10, 5));
    }

    // CAJA NEGRA - dividendo negativo (otra partición de equivalencia).
    @Test
    void dividirConNegativos() {
        assertEquals(-3, calc.dividir(-9, 3));
    }

    // CAJA NEGRA - dividendo cero (caso especial: 0 / b = 0).
    @Test
    void dividirCeroEntreNumero() {
        assertEquals(0, calc.dividir(0, 7));
    }

    // CAJA BLANCA - fuerza el Camino 1 (b == 0): la rama del if y la validación.
    // También es valor límite (b = 0) de caja negra.
    @Test
    void dividirPorCeroLanzaExcepcion() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> calc.dividir(10, 0)
        );
        assertEquals("No se puede dividir entre cero", ex.getMessage());
    }
}
