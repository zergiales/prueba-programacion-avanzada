public class StarvationEjemplo {

    public static void main(String[] args) {

        Object caja = new Object();

        Thread clienteNormal = new Thread(() -> {
            while (true) {
                synchronized (caja) {
                    System.out.println("Cliente normal logró ser atendido.");
                }
            }
        });

        Thread clientePrioritario = new Thread(() -> {
            while (true) {
                synchronized (caja) {
                    System.out.println("Cliente prioritario está siendo atendido.");
                }
            }
        });

        clientePrioritario.setPriority(Thread.MAX_PRIORITY);
        clienteNormal.setPriority(Thread.MIN_PRIORITY);

        clientePrioritario.start();
        clienteNormal.start();
    }
}