public class CajaRegistradora {

    static int totalVentas = 0;

    // Método sincronizado: solo un hilo puede entrar a la vez
    public static synchronized void registrarVenta() {
        totalVentas++;
    }

    public static void main(String[] args) throws InterruptedException {

        Runnable cajero = () -> {
            for (int i = 0; i < 1000; i++) {
                registrarVenta();
            }
        };

        Thread cajero1 = new Thread(cajero);
        Thread cajero2 = new Thread(cajero);

        cajero1.start();
        cajero2.start();

        cajero1.join();
        cajero2.join();

        System.out.println("Total de ventas registradas: " + totalVentas);
    }
}