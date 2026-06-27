public class RoundRobin {

    static class Robot extends Thread{
        public Robot(String nombre){
            super(nombre);

        }

        @Override
        public void run(){
            for (int i=1; i<=5; i++){

                System.out.println(
                        getName() + "ejecutando ciclo"+i
                );

                try{
                    Thread.sleep(500);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }

            }




        }
    }

    public static void main(String[] args){
        new Robot("Robot A").start();
        new Robot("Robot B").start();
        new Robot("Robot C").start();
    }

}
