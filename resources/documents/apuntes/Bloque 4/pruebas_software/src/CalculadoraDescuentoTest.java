import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraDescuentoTest {

    @Test
    void clienteVipConCompraMayorA100Recibe20PorCiento() {
        CalculadoraDescuento calculadora = new CalculadoraDescuento();

        double resultado = calculadora.calcularPrecioFinal(100, true);

        assertEquals(80.0, resultado);
    }

    @Test
    void clienteNoVipConCompraMayorA100Recibe10PorCiento() {
        CalculadoraDescuento calculadora = new CalculadoraDescuento();

        double resultado = calculadora.calcularPrecioFinal(100, false);

        assertEquals(90.0, resultado);
    }

    @Test
    void compraMenorA100NoRecibeDescuento() {
        CalculadoraDescuento calculadora = new CalculadoraDescuento();

        double resultado = calculadora.calcularPrecioFinal(50, true);

        assertEquals(50.0, resultado);
    }

    @Test
    void precioCeroDebeLanzarExcepcion() {
        CalculadoraDescuento calculadora = new CalculadoraDescuento();

        assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calcularPrecioFinal(0, true);
        });
    }
}