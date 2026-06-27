import java.util.*;

class Miembro {
    private final String nombre;                    // Identidad del miembro
    public Miembro(String nombre) { this.nombre = nombre; } // Constructor
    public String getNombre() { return nombre; }    // Getter
}

class Equipo {
    private final String nombre;                    // Identidad del equipo
    private final List<Miembro> miembros = new ArrayList<>(); // Lista de miembros

    public Equipo(String nombre) { this.nombre = nombre; }    // Constructor

    public void agregar(Miembro m) {                // Añadir miembro
        if (miembros.size() >= 5)                   // Chequea tope (5)
            throw new IllegalStateException("Un equipo no puede tener más de 5 miembros");
        if (!miembros.contains(m)) miembros.add(m); // Evita duplicados y añade
    }

    public void quitar(Miembro m) {                 // Quitar miembro
        miembros.remove(m);                         // Lo saca del equipo
    }

    public void validar() {                         // Validación de piso (2)
        if (miembros.size() < 2)
            throw new IllegalStateException("Un equipo debe tener al menos 2 miembros");
    }

    public List<Miembro> getMiembros() { return List.copyOf(miembros); } // Vista inmutable
    public String getNombre() { return nombre; }    // Getter nombre
}
