import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EvaluadorSumaTest {
//camino 1 suma > 10
    @Test
    void debeRetornarMayorA10() {
        EvaluadorSuma evaluador = new EvaluadorSuma();

        String resultado = evaluador.evaluar(6, 6);

        assertEquals("Mayor a 10", resultado);
    }
//camino 2 suma <=10
    @Test
    void debeRetornar10OMenos() {
        EvaluadorSuma evaluador = new EvaluadorSuma();

        String resultado = evaluador.evaluar(2, 4);

        assertEquals("10 o menos", resultado);
    }
}