public class DeadlockCena {

    public static void main(String[] args) {

        Object cuchillo = new Object();
        Object tenedor = new Object();

        Thread persona1 = new Thread(() -> {
            synchronized (cuchillo) {
                System.out.println("Persona 1 tomó el cuchillo.");

                try { Thread.sleep(1000); } catch (InterruptedException e) {}

                synchronized (tenedor) {
                    System.out.println("Persona 1 tomó el tenedor.");
                }
            }
        });

        Thread persona2 = new Thread(() -> {
            synchronized (tenedor) {
                System.out.println("Persona 2 tomó el tenedor.");

                try { Thread.sleep(1000); } catch (InterruptedException e) {}

                synchronized (cuchillo) {
                    System.out.println("Persona 2 tomó el cuchillo.");
                }
            }
        });

        persona1.start();
        persona2.start();
    }
}