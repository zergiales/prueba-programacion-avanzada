public class Apropiativa {

    public static void main(String[] args) {

        Thread rover = new Thread(() -> {

            for(int i=1;i<=20;i++) {

                System.out.println("Rover trabajando");

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        });

        Thread emergencia = new Thread(() -> {

            for(int i=1;i<=5;i++) {

                System.out.println("!!! EMERGENCIA !!!");

            }

        });

        rover.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        emergencia.start();
    }
}