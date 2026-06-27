import modelo.Persona;
import vista.PersonaView;
import controlador.PersonaController;



public class Main {
    public static void main(String[] args) {
        Persona modelo = new Persona();
        PersonaView vista = new PersonaView();
        new PersonaController(modelo, vista);
    }
}
