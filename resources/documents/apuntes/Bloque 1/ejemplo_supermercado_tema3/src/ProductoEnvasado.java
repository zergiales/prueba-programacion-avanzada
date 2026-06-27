public class ProductoEnvasado extends Producto {
    private double pesoKg;

    public ProductoEnvasado(String nombre, double precioBase, int stock, double pesoKg) {
        super(nombre, precioBase, stock);
        this.pesoKg = pesoKg;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase * 1.10;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " | Peso: " + pesoKg + " kg";
    }
}