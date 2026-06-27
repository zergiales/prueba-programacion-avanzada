import java.util.ArrayList;
import java.util.List;

/**
 * Clase genérica que representa un nodo de un árbol.
 * Cada nodo puede tener varios hijos (estructura jerárquica tipo árbol).
 */
public class Nodo<T> {
    private T valor;
    private List<Nodo<T>> hijos;

    public Nodo(T valor) {
        this.valor = valor;
        this.hijos = new ArrayList<>();
    }

    // Agrega un nuevo hijo al nodo actual
    public void agregarHijo(Nodo<T> hijo) {
        hijos.add(hijo);
    }

    public T getValor() {
        return valor;
    }

    public List<Nodo<T>> getHijos() {
        return hijos;
    }

    /**
     * Imprime el árbol con indentación, de forma recursiva.
     * @param prefijo Indica el nivel de profundidad (para la sangría visual).
     */
    public void imprimir(String prefijo) {
        System.out.println(prefijo + "- " + valor);
        for (Nodo<T> hijo : hijos) {
            hijo.imprimir(prefijo + "  ");
        }
    }
}
