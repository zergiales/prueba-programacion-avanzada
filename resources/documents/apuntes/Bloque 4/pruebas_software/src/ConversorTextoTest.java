import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConversorTextoTest {

    @Test
    void debeConvertirMinusculasAMayusculas() {
        ConversorTexto conversor = new ConversorTexto();

        String resultado = conversor.convertirAMayusculas("hola");

        assertEquals("HOLA", resultado);
    }

    @Test
    void debeMantenerMayusculas() {
        ConversorTexto conversor = new ConversorTexto();

        String resultado = conversor.convertirAMayusculas("Hola");

        assertEquals("HOLA", resultado);
    }

    @Test
    void debeAceptarTextoVacio() {
        ConversorTexto conversor = new ConversorTexto();

        String resultado = conversor.convertirAMayusculas("");

        assertEquals("", resultado);
    }
}