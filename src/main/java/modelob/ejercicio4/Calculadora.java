package modelob.ejercicio4;

/**
 * Pregunta 4 (Modelo B) - Refactorización y pruebas.
 *
 * Método original:
 *     public int dividir(int a, int b) { return a / b; }
 *
 * Problema: si b == 0 lanza ArithmeticException ("/ by zero") sin control.
 * Refactor: validamos la entrada y lanzamos una excepción clara y controlada.
 */
public class Calculadora {

    public int dividir(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("No se puede dividir entre cero");
        }
        return a / b;
    }
}
