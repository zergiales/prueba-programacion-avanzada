public class Banco {

    private int saldo = 1000;

    public synchronized void retirar(int cantidad) {//añadimos synchronized
        if (saldo >= cantidad) {
            saldo = saldo - cantidad;
        }
    }

    public int getSaldo() {
        return saldo;
    }
}