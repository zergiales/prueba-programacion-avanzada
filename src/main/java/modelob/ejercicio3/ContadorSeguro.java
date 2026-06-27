package modelob.ejercicio3;

/**
 * Pregunta 3 (Modelo B) - Sincronización con bloque synchronized.
 *
 * Dos hilos incrementan 1000 veces cada uno -> el resultado correcto es 2000.
 * Sin sincronización, "contador++" (leer-modificar-escribir) provoca una
 * condición de carrera y el resultado sería un número aleatorio < 2000.
 *
 * Como 'contador' es static, el cerrojo (monitor) también debe ser static.
 */
public class ContadorSeguro {
    private static int contador = 0;
    private static final Object lock = new Object(); // monitor/cerrojo compartido

    public static void main(String[] args) throws InterruptedException {
        Runnable tarea = () -> {
            for (int i = 0; i < 1000; i++) {
                incrementar();
            }
        };

        Thread t1 = new Thread(tarea);
        Thread t2 = new Thread(tarea);

        t1.start();
        t2.start();

        t1.join(); // el hilo main espera a que t1 termine
        t2.join(); // el hilo main espera a que t2 termine

        System.out.println("Contador final: " + contador);
    }

    public static void incrementar() {
        synchronized (lock) {   // sección crítica: solo un hilo a la vez
            contador++;
        }
    }
}
