import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class ListaCompartida {

    private static List<Integer> numeros =Collections.synchronizedList(new ArrayList<>());//problema de concurrencia con la lista
//le agregamos Collections.synchronizedList
    public static void main(String[] args) throws InterruptedException {

        Thread h1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                numeros.add(i);
            }
        });

        Thread h2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                numeros.add(i);
            }
        });

        h1.start();
        h2.start();

        h1.join();
        h2.join();

        System.out.println(numeros.size());
    }
}