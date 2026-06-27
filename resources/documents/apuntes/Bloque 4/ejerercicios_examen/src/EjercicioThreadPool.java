import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EjercicioThreadPool {

    public static void main(String[] args) {

        // COMPLETAR: crear pool de 3 hilos
        ExecutorService executor = Executors.newFixedThreadPool(3);


        for (int i = 1; i <= 6; i++) {
            int tarea = i;

            executor.submit(() -> {
                System.out.println("Ejecutando tarea " + tarea
                        + " en " + Thread.currentThread().getName());
            });
        }

        // COMPLETAR: cerrar executor
        executor.shutdown();
    }
}