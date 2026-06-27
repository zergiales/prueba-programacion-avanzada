import java.util.ArrayList;
import java.util.List;

public class Carrito {
    private Cliente cliente;
    private List<ItemCarrito> items;

    public Carrito(Cliente cliente) {
        this.cliente = cliente;
        this.items = new ArrayList<>();
    }

    public void agregarProducto(Producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser null.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }

        producto.vender(cantidad);
        items.add(new ItemCarrito(producto, cantidad));
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemCarrito item : items) {
            total += item.getProducto().calcularPrecioFinal() * item.getCantidad();
        }
        return total;
    }

    public void mostrarTicket() {
        System.out.println("==================================================");
        System.out.println("                SUPERMERCADO JAVA");
        System.out.println("==================================================");
        System.out.println(cliente);
        System.out.println("--------------------------------------------------");

        for (ItemCarrito item : items) {
            Producto producto = item.getProducto();
            int cantidad = item.getCantidad();
            double precioUnitario = producto.calcularPrecioFinal();
            double subtotal = precioUnitario * cantidad;

            System.out.printf("%-20s x%-3d %8.2f -> %8.2f%n",
                    producto.getNombre(), cantidad, precioUnitario, subtotal);
        }

        System.out.println("--------------------------------------------------");
        System.out.printf("TOTAL: %.2f%n", calcularTotal());
        System.out.println("==================================================");
    }
}