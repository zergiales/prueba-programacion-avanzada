import java.util.Random;
import java.util.concurrent.Semaphore;

/*
 * Clase principal de la aplicación.
 * Simula una misión lunar con varios rovers trabajando al mismo tiempo.
 */
public class ExploracionLunar {

    public static void main(String[] args) {

        /*
         * Semáforo:
         * Solo 2 rovers pueden usar la antena de comunicación al mismo tiempo.
         */
        Semaphore antenaComunicacion = new Semaphore(2);

        /*
         * Monitor:
         * Controla el acceso al almacén compartido de muestras lunares.
         */
        AlmacenMuestras almacen = new AlmacenMuestras(5);

        /*
         * Creamos varios rovers.
         * Cada rover será un hilo independiente.
         */
        Thread rover1 = new Thread(new Rover("Rover-A", antenaComunicacion, almacen));
        Thread rover2 = new Thread(new Rover("Rover-B", antenaComunicacion, almacen));
        Thread rover3 = new Thread(new Rover("Rover-C", antenaComunicacion, almacen));
        Thread rover4 = new Thread(new Rover("Rover-D", antenaComunicacion, almacen));

        /*
         * Creamos un módulo recolector.
         * Este hilo retira muestras del almacén para analizarlas.
         */
        Thread laboratorio = new Thread(new Laboratorio(almacen));

        /*
         * Iniciamos todos los hilos.
         */
        rover1.start();
        rover2.start();
        rover3.start();
        rover4.start();
        laboratorio.start();
    }
}

/*
 * Clase Rover.
 * Cada rover representa una unidad autónoma que explora la superficie lunar.
 */
class Rover implements Runnable {

    private String nombre;
    private Semaphore antenaComunicacion;
    private AlmacenMuestras almacen;
    private Random random = new Random();

    public Rover(String nombre, Semaphore antenaComunicacion, AlmacenMuestras almacen) {
        this.nombre = nombre;
        this.antenaComunicacion = antenaComunicacion;
        this.almacen = almacen;
    }

    @Override
    public void run() {

        try {
            /*
             * Cada rover realizará 3 ciclos de exploración.
             */
            for (int i = 1; i <= 3; i++) {

                System.out.println(nombre + " inicia exploración lunar " + i);

                /*
                 * El rover necesita comunicarse con la base.
                 * Pero la antena es un recurso limitado.
                 */
                System.out.println(nombre + " solicita uso de antena.");

                antenaComunicacion.acquire();

                /*
                 * Desde aquí el rover posee permiso para usar la antena.
                 */
                System.out.println(nombre + " está usando la antena de comunicación.");

                Thread.sleep(random.nextInt(1000) + 500);

                System.out.println(nombre + " libera la antena.");

                antenaComunicacion.release();

                /*
                 * Simulación de exploración y recolección de muestras.
                 */
                System.out.println(nombre + " está recolectando muestras lunares.");

                Thread.sleep(random.nextInt(1500) + 500);

                String muestra = "Muestra-" + nombre + "-" + i;

                /*
                 * El rover intenta depositar la muestra.
                 * Si el almacén está lleno, deberá esperar.
                 */
                almacen.depositarMuestra(muestra, nombre);

                Thread.sleep(random.nextInt(1000) + 500);
            }

            System.out.println(nombre + " finalizó todas sus exploraciones.");

        } catch (InterruptedException e) {
            System.out.println(nombre + " fue interrumpido.");
            Thread.currentThread().interrupt();
        }
    }
}

/*
 * Monitor:
 * Esta clase representa un recurso compartido protegido.
 *
 * Usa synchronized para asegurar exclusión mutua.
 * Usa wait() para esperar cuando no se puede continuar.
 * Usa notifyAll() para avisar a otros hilos que el estado cambió.
 */
class AlmacenMuestras {

    private String[] muestras;
    private int cantidad = 0;
    private int capacidad;

    public AlmacenMuestras(int capacidad) {
        this.capacidad = capacidad;
        this.muestras = new String[capacidad];
    }

    /*
     * Método sincronizado.
     * Solo un hilo puede ejecutar este método a la vez.
     */
    public synchronized void depositarMuestra(String muestra, String rover) throws InterruptedException {

        /*
         * Si el almacén está lleno, el rover debe esperar.
         */
        while (cantidad == capacidad) {
            System.out.println(rover + " espera: almacén lleno.");
            wait();
        }

        /*
         * Se deposita la muestra.
         */
        muestras[cantidad] = muestra;
        cantidad++;

        System.out.println(rover + " depositó " + muestra);
        System.out.println("Muestras en almacén: " + cantidad + "/" + capacidad);

        /*
         * Avisamos a los hilos esperando que el almacén cambió de estado.
         */
        notifyAll();
    }

    /*
     * Método sincronizado para retirar muestras.
     */
    public synchronized String retirarMuestra() throws InterruptedException {

        /*
         * Si no hay muestras, el laboratorio debe esperar.
         */
        while (cantidad == 0) {
            System.out.println("Laboratorio espera: no hay muestras disponibles.");
            wait();
        }

        /*
         * Retiramos la última muestra almacenada.
         */
        cantidad--;
        String muestra = muestras[cantidad];
        muestras[cantidad] = null;

        System.out.println("Laboratorio retiró " + muestra);
        System.out.println("Muestras en almacén: " + cantidad + "/" + capacidad);

        /*
         * Avisamos a los rovers que puede haber espacio disponible.
         */
        notifyAll();

        return muestra;
    }
}

/*
 * Clase Laboratorio.
 * Consume muestras del almacén para analizarlas.
 */
class Laboratorio implements Runnable {

    private AlmacenMuestras almacen;
    private Random random = new Random();

    public Laboratorio(AlmacenMuestras almacen) {
        this.almacen = almacen;
    }

    @Override
    public void run() {

        try {
            /*
             * Hay 4 rovers y cada uno genera 3 muestras.
             * Total: 12 muestras.
             */
            for (int i = 1; i <= 12; i++) {

                String muestra = almacen.retirarMuestra();

                System.out.println("Laboratorio analiza " + muestra);

                Thread.sleep(random.nextInt(2000) + 1000);
            }

            System.out.println("Laboratorio finalizó el análisis de todas las muestras.");

        } catch (InterruptedException e) {
            System.out.println("Laboratorio interrumpido.");
            Thread.currentThread().interrupt();
        }
    }
}