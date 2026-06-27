import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidadorNumeroTest {

    @Test
    void debeRechazarNumeroMenorAlLimiteInferior() {
        ValidadorNumero validador = new ValidadorNumero();

        assertFalse(validador.estaEnRango(9));
    }

    @Test
    void debeAceptarLimiteInferior() {
        ValidadorNumero validador = new ValidadorNumero();

        assertTrue(validador.estaEnRango(10));
    }

    @Test
    void debeAceptarLimiteSuperior() {
        ValidadorNumero validador = new ValidadorNumero();

        assertTrue(validador.estaEnRango(21));
    }

    @Test
    void debeRechazarNumeroMayorAlLimiteSuperior() {
        ValidadorNumero validador = new ValidadorNumero();

        assertFalse(validador.estaEnRango(22));
    }
}