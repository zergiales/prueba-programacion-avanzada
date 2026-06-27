import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidadorEdadTest {

    @Test
    void edad17DebeSerMenor() {
        ValidadorEdad validador = new ValidadorEdad();

        // COMPLETAR
        assertFalse(validador.esAdulto(17));
    }

    @Test
    void edad18DebeSerAdulto() {
        ValidadorEdad validador = new ValidadorEdad();

        // COMPLETAR
        assertTrue(validador.esAdulto(18))
    }
}