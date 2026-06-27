package modelob.ejercicio1;

import java.util.List;

/**
 * Demuestra el polimorfismo: tratamos todos los archivos como Procesable
 * y cada uno ejecuta SU propia versión de procesar().
 */
public class Main {
    public static void main(String[] args) {
        List<Procesable> archivos = List.of(new Audio(), new Video(), new Imagen());

        for (Procesable archivo : archivos) {
            archivo.procesar();
        }
    }
}
