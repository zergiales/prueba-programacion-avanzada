/**
 * Ejemplo educativo del patrón TreeView usando una estructura de árbol.
 * Este ejemplo imprime la jerarquía de una empresa.
 */
public class Main {
    public static void main(String[] args) {

        // 1️⃣ Crear el nodo raíz
        Nodo<String> raiz = new Nodo<>("Empresa");

        // 2️⃣ Crear ramas principales
        Nodo<String> depVentas = new Nodo<>("Departamento Ventas");
        Nodo<String> depIT = new Nodo<>("Departamento IT");
        Nodo<String> depRRHH = new Nodo<>("Recursos Humanos");

        // 3️⃣ Agregar ramas al nodo raíz
        raiz.agregarHijo(depVentas);
        raiz.agregarHijo(depIT);
        raiz.agregarHijo(depRRHH);

        // 4️⃣ Agregar subniveles
        depVentas.agregarHijo(new Nodo<>("Ventas Nacionales"));
        depVentas.agregarHijo(new Nodo<>("Ventas Internacionales"));

        Nodo<String> soporte = new Nodo<>("Soporte");
        Nodo<String> desarrollo = new Nodo<>("Desarrollo");
        depIT.agregarHijo(soporte);
        depIT.agregarHijo(desarrollo);

        desarrollo.agregarHijo(new Nodo<>("Backend"));
        desarrollo.agregarHijo(new Nodo<>("Frontend"));

        // 5️⃣ Mostrar el árbol completo
        System.out.println("Estructura jerárquica de la empresa:\n");
        raiz.imprimir("");
    }
}
