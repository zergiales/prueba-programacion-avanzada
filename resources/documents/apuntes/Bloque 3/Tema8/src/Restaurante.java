import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ArrayBlockingQueue;

public class Restaurante {

    public static void main(String[] args) {

        // La bandeja solo puede tener 5 platos
        BlockingQueue<String> bandeja = new ArrayBlockingQueue<>(5);

        Thread cocinero = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    String plato = "Plato " + i;
                    bandeja.put(plato); // Si la bandeja está llena, espera
                    System.out.println("Cocinero preparó: " + plato);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread mozo = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    String plato = bandeja.take(); // Si no hay platos, espera
                    System.out.println("Mozo entregó: " + plato);
                    Thread.sleep(1500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        cocinero.start();
        mozo.start();
    }
}