import java.util.concurrent.Semaphore;

public class Estacionamiento {

    public static void main(String[] args) {

        // Solo hay 3 lugares disponibles
        Semaphore lugares = new Semaphore(3);

        for (int i = 1; i <= 8; i++) {
            int numeroAuto = i;

            new Thread(() -> {
                try {
                    System.out.println("Auto " + numeroAuto + " espera lugar.");

                    // El auto intenta entrar
                    lugares.acquire();

                    System.out.println("Auto " + numeroAuto + " entró al estacionamiento.");

                    Thread.sleep(3000); // Simula que el auto está estacionado

                    System.out.println("Auto " + numeroAuto + " salió.");

                    // Libera el lugar
                    lugares.release();

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}