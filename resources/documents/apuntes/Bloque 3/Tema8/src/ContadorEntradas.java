public class ContadorEntradas {

    static int entradasVendidas = 0;

    public static void main(String[] args) throws InterruptedException {

        Runnable venta = () -> {
            for (int i = 0; i < 1000; i++) {
                entradasVendidas++; // Región crítica sin protección
            }
        };

        Thread vendedor1 = new Thread(venta);
        Thread vendedor2 = new Thread(venta);

        vendedor1.start();
        vendedor2.start();

        vendedor1.join();
        vendedor2.join();

        System.out.println("Entradas vendidas: " + entradasVendidas);
    }
}