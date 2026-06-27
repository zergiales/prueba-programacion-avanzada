public abstract class Producto {
    protected String nombre;
    protected double precioBase;
    protected int stock;

    public Producto(String nombre, double precioBase, int stock) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    public abstract double calcularPrecioFinal();

    public String mostrarInfo() {
        return nombre + " | Precio base: " + String.format("%.2f", precioBase)
                + " | Stock: " + stock;
    }

    public void vender(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        if (cantidad > stock) {
            throw new IllegalArgumentException("No hay suficiente stock de " + nombre + ".");
        }
        stock -= cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public static String politicaDevolucion() {
        return "Devoluciones permitidas dentro de los 7 días con ticket.";
    }
}