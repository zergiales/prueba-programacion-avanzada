import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SumadorTest {

    @Test
    void debeRetornar0CuandoNEs0() {
        Sumador sumador = new Sumador();

        int resultado = sumador.sumarHastaN(0);

        assertEquals(0, resultado);
    }

    @Test
    void debeSumarHasta1() {
        Sumador sumador = new Sumador();

        int resultado = sumador.sumarHastaN(1);

        assertEquals(1, resultado);
    }

    @Test
    void debeSumarHasta3() {
        Sumador sumador = new Sumador();

        int resultado = sumador.sumarHastaN(3);

        assertEquals(6, resultado);
    }
}