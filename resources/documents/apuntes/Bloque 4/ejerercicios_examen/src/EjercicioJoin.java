public class EjercicioJoin {

    public static void main(String[] args) throws InterruptedException {

        Thread descarga = new Thread(() -> {
            System.out.println("Descargando archivo...");
        });

        Thread procesamiento = new Thread(() -> {
            System.out.println("Procesando archivo...");
        });

        descarga.start();
        procesamiento.start();

        // COMPLETAR AQUÍ
        descarga.join();
        procesamiento.join();

        System.out.println("Proceso finalizado");
    }
}