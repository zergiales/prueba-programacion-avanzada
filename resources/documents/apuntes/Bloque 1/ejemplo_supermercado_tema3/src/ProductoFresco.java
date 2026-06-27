public class ProductoFresco extends Producto {
    private int diasParaVencer;

    public ProductoFresco(String nombre, double precioBase, int stock, int diasParaVencer) {
        super(nombre, precioBase, stock);
        this.diasParaVencer = diasParaVencer;
    }

    @Override
    public double calcularPrecioFinal() {
        if (diasParaVencer <= 2) {
            return precioBase * 0.80;
        }
        return precioBase;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " | Días para vencer: " + diasParaVencer;
    }
}