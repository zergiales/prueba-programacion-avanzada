import java.util.ArrayList;
import java.util.List;

public class SupermercadoApp {

    public static void mostrarPrecioProducto(Producto producto) {
        System.out.printf("%s: precio final = %.2f%n",
                producto.getNombre(), producto.calcularPrecioFinal());
    }

    public static void mostrarSalarioEmpleado(Empleado empleado) {
        System.out.printf("%s | Salario: %.2f%n",
                empleado.presentarse(), empleado.calcularSalario());
    }

    public static void procesarProducto(Producto producto) {
        System.out.println("Procesando producto...");
        System.out.println(producto.mostrarInfo());
        System.out.printf("Precio final: %.2f%n", producto.calcularPrecioFinal());
    }

    public static void main(String[] args) {
        Producto leche = new ProductoFresco("Leche", 1.50, 20, 1);
        Producto manzana = new ProductoFresco("Manzana", 0.80, 50, 5);
        Producto arroz = new ProductoEnvasado("Arroz", 2.00, 30, 1.0);
        Producto detergente = new ProductoLimpieza("Detergente", 3.50, 15, true);

        List<Producto> productos = new ArrayList<>();
        productos.add(leche);
        productos.add(manzana);
        productos.add(arroz);
        productos.add(detergente);

        System.out.println("\n--- INFORMACIÓN DE PRODUCTOS ---");
        for (Producto p : productos) {
            System.out.println(p.mostrarInfo());
        }

        System.out.println("\n--- LIGADURA ESTÁTICA ---");
        System.out.println(Producto.politicaDevolucion());

        System.out.println("\n--- POLIMORFISMO EN PRODUCTOS ---");
        for (Producto p : productos) {
            mostrarPrecioProducto(p);
        }

        System.out.println("\n--- PRINCIPIO DE SUSTITUCIÓN DE LISKOV ---");
        for (Producto p : productos) {
            procesarProducto(p);
        }

        System.out.println("\n--- POLIMORFISMO EN EMPLEADOS ---");
        Empleado e1 = new Cajero("Ana", 160, 6.5);
        Empleado e2 = new Reponedor("Luis", 1200);

        List<Empleado> empleados = new ArrayList<>();
        empleados.add(e1);
        empleados.add(e2);

        for (Empleado e : empleados) {
            mostrarSalarioEmpleado(e);
        }

        System.out.println("\n--- CARRITO Y TICKET ---");
        Cliente cliente = new Cliente("Carlos");
        Carrito carrito = new Carrito(cliente);

        carrito.agregarProducto(leche, 2);
        carrito.agregarProducto(arroz, 1);
        carrito.agregarProducto(detergente, 1);

        carrito.mostrarTicket();

        System.out.println("\n--- STOCK DESPUÉS DE LA VENTA ---");
        for (Producto p : productos) {
            System.out.println(p.getNombre() + ": stock restante = " + p.getStock());
        }
    }
}