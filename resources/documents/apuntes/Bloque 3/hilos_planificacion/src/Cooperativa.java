// dos astronautas comparten un instrumento cientifico

public class Cooperativa {

    static class Astronauta extends Thread {

        public Astronauta(String nombre) {
            super(nombre);
        }

        @Override
        public void run() {

            for(int i=1;i<=5;i++) {

                System.out.println(
                        getName() +
                                " trabajando");

                Thread.yield();
            }
        }
    }

    public static void main(String[] args) {

        new Astronauta("Alice").start();
        new Astronauta("Bob").start();
    }
}