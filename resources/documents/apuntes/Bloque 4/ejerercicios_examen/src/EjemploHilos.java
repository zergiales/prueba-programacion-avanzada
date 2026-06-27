public class EjemploHilos {

    public static void main(String[] args) {

        Thread hilo1 = new Thread(() -> {
            System.out.println("Ejecutando hilo 1");
        });

        Thread hilo2 = new Thread(() -> {
            System.out.println("Ejecutando hilo 2");
        });
        /*
        hilo1.run();//error el metodo run no crea un nuevo hilo
        hilo2.run();//error el metodo run no crea un nuevo hilo */

        hilo1.start();
        hilo2.start();
    }
}