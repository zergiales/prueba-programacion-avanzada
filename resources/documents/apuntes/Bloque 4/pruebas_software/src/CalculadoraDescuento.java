public class CalculadoraDescuento {

    public double calcularPrecioFinal(double precio, boolean esClienteVip) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero");
        }

        double descuento = 0;

        if (precio >= 100 && esClienteVip) {
            descuento = 0.20;
        } else if (precio >= 100) {
            descuento = 0.10;
        }

        return precio - (precio * descuento);
    }
}