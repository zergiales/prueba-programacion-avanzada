import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidadorCodigoTest {

    @Test
    void codigoCorrectoDebeSerValido() {
        ValidadorCodigo validador = new ValidadorCodigo();

        // COMPLETAR
        assertTrue(validador.codigoValido("ABC123"));
    }

    @Test
    void codigoConLetrasMinusculasDebeSerInvalido() {
        ValidadorCodigo validador = new ValidadorCodigo();

        // COMPLETAR
        assertFalse(validador.codigoValido("abc123"));
    }

    @Test
    void codigoNuloDebeSerInvalido() {
        ValidadorCodigo validador = new ValidadorCodigo();

        // COMPLETAR
        assertFalse(validador.codigoValido(null));
    }
}