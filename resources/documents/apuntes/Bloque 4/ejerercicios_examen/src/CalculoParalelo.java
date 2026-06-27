public class CalculoParalelo {

    static int resultado = 0;

    public static void main(String[] args) throws  InterruptedException{

        Thread hilo = new Thread(() -> {
            resultado = 10 + 20;// puede darme como resultado 0 porque el hilo principal no espera a
            // que termine el hilo secundario
        });

        hilo.start();

        hilo.join();//hace que el hilo principal espera hasta que el otro hilo termine
        //sin join, el main puede imprimir antes de que el calculo haya finalizado.

        System.out.println("Resultado: " + resultado);
    }
}