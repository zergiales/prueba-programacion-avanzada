import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ModeloNM {

    static class Tarea implements Runnable {

        private final int id;

        public Tarea(int id) {
            this.id = id;
        }

        @Override
        public void run() {

            System.out.println(
                    "Tarea " + id +
                            " ejecutada por " +
                            Thread.currentThread().getName()
            );

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {

        ExecutorService pool =
                Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 10; i++) {
            pool.submit(new Tarea(i));
        }

        pool.shutdown();
    }
}