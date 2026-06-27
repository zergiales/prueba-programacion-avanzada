import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidadorPasswordTest {

    @Test
    void debeAceptarPasswordDe6Digitos() {
        ValidadorPassword validador = new ValidadorPassword();

        assertTrue(validador.esValida("123456"));
    }

    @Test
    void debeRechazarPasswordConMenosDe6Digitos() {
        ValidadorPassword validador = new ValidadorPassword();

        assertFalse(validador.esValida("12345"));
    }

    @Test
    void debeRechazarPasswordConLetras() {
        ValidadorPassword validador = new ValidadorPassword();

        assertFalse(validador.esValida("abcdef"));
    }

    @Test
    void debeRechazarPasswordConMasDe6Digitos() {
        ValidadorPassword validador = new ValidadorPassword();

        assertFalse(validador.esValida("1234567"));
    }
}