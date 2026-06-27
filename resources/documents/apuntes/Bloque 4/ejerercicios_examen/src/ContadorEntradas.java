import java.util.concurrent.atomic.AtomicInteger;


public class ContadorEntradas {

    //private int contador = 0;
    private AtomicInteger contador = new AtomicInteger(0);

      //2-AtomicInteger

    public void incrementar() {
        contador.incrementAndGet();
    }
    public int getContador(){
        return contador.get();
    }

//1 - LO SOLUCIONAMOS CON SYNCHRONIZED PARA EVITAR LA CONDICION DE CARRERA
    /*public synchronized void incrementar(){
        contador++;
    }*/

    //OBJETO CONDICION DE CARRERA
    //public void incrementar() {
      //  contador++;
    //}

    public int getContador() {
        return contador;
    };

    public static void main(String[] args) throws InterruptedException {
        ContadorEntradas contador = new ContadorEntradas();

        Thread h1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                contador.incrementar();
            }
        });

        Thread h2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                contador.incrementar();
            }
        });

        h1.start();
        h2.start();

        h1.join();
        h2.join();

        System.out.println("Resultado final: " + contador.getContador());
    }
}