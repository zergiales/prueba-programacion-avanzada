public class ModeloN1 {

    static synchronized void usarRecursos(String nombre){
        System.out.println(nombre + " esta usando el recurso");

        try{
            Thread.sleep(2000);

        }catch (InterruptedException e){
            e.printStackTrace();

        }

        System.out.println(nombre + " termino");
    }

    public static void main(String[] args){
        Runnable tarea = () ->
                usarRecursos(Thread.currentThread().getName());

        new Thread(tarea, "U1").start();
        new Thread(tarea, "U2").start();
        new Thread(tarea, "U3").start();
        new Thread(tarea, "U4").start();




    }


}
