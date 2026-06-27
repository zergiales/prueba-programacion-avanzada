package modelob.ejercicio1;

public class Video implements Procesable {
    @Override
    public void procesar() {
        System.out.println("Procesando vídeo: comprimiendo y ajustando resolución");
    }
}
