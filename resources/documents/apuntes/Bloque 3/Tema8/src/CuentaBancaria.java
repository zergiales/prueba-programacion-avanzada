public class CuentaBancaria {

    private int saldo = 1000;

    // Método sincronizado: funciona como monitor
    public synchronized void retirar(int cantidad, String persona) {

        if (saldo >= cantidad) {
            System.out.println(persona + " va a retirar " + cantidad);

            saldo -= cantidad;

            System.out.println(persona + " retiró. Saldo actual: " + saldo);
        } else {
            System.out.println(persona + " no pudo retirar. Saldo insuficiente.");
        }
    }

    public static void main(String[] args) {

        CuentaBancaria cuenta = new CuentaBancaria();

        Thread persona1 = new Thread(() -> cuenta.retirar(700, "Ana"));
        Thread persona2 = new Thread(() -> cuenta.retirar(700, "Luis"));

        persona1.start();
        persona2.start();
    }
}