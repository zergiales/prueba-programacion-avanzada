public class ProductoLimpieza extends Producto {
    private boolean esToxico;

    public ProductoLimpieza(String nombre, double precioBase, int stock, boolean esToxico) {
        super(nombre, precioBase, stock);
        this.esToxico = esToxico;
    }

    @Override
    public double calcularPrecioFinal() {
        if (esToxico) {
            return precioBase * 1.15;
        }
        return precioBase * 1.05;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " | Tóxico: " + esToxico;
    }
}