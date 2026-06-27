package modelob.ejercicio1;

public class Imagen implements Procesable {
    @Override
    public void procesar() {
        System.out.println("Procesando imagen: redimensionando y aplicando filtros");
    }
}
