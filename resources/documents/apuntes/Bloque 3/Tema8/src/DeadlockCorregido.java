public class DeadlockCorregido {

    public static void main(String[] args) {

        Object cuchillo = new Object();
        Object tenedor = new Object();

        Runnable comer = () -> {
            synchronized (cuchillo) {
                System.out.println(Thread.currentThread().getName() + " tomó el cuchillo.");

                synchronized (tenedor) {
                    System.out.println(Thread.currentThread().getName() + " tomó el tenedor.");
                    System.out.println(Thread.currentThread().getName() + " puede comer.");
                }
            }
        };

        Thread persona1 = new Thread(comer, "Persona 1");
        Thread persona2 = new Thread(comer, "Persona 2");

        persona1.start();
        persona2.start();
    }
}