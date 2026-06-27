public class Prioridades {

    public static void main(String[] args) {

        Thread alta = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Hilo alta prioridad");
            }
        });

        Thread baja = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Hilo baja prioridad");
            }
        });

        alta.setPriority(Thread.MAX_PRIORITY);
        baja.setPriority(Thread.MIN_PRIORITY);

        baja.start();
        alta.start();
    }
}

// Garantiza que el hilo de prioridad alta termine primero?, no las prioridades
//son una sugerencia para el planificador de hilos, pero no garantiza el orden exacto de ejecucion
