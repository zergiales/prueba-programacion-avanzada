public class ModeloUnoAUno {

    static class Modulo extends Thread {

        public Modulo(String nombre) {
            super(nombre);
        }

        @Override
        public void run() {

            for (int i = 1; i <= 5; i++) {

                System.out.println(
                        getName() +
                                " ejecutando ciclo " + i
                );

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {

        new Modulo("Rover").start();
        new Modulo("Comunicaciones").start();
        new Modulo("Energía").start();
        new Modulo("Emergencia").start();
    }
}