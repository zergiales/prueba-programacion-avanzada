//Emergencia -> prioridad máxima
//Energia -> prioridad alta
//Comunicaciones -> media
//Rover -> baja


public class Prioridades {

    static class Modulo extends Thread{
        public Modulo(String nombre){
            super(nombre);
        }
        @Override
        public void run(){
            for(int i=1;i<=10;i++){
                System.out.println(
                        getName()+ "prioridad"+getPriority()
                );
                Thread.yield();
            }
        }

    }

    public static void main(String[] args){
        Modulo rover = new Modulo("Rover");
        Modulo energia = new Modulo("Energia");
        Modulo emergencia = new Modulo("Emergencia");

        rover.setPriority(1);
        energia.setPriority(7);
        emergencia.setPriority(10);

        rover.start();
        energia.start();
        emergencia.start();
    }
}
