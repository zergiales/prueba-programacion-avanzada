import java.util.*;

class Profesor {
    private final String nombre;                    // Identidad del profesor
    private Departamento depto;                     // Cada profesor pertenece a UN departamento (1)

    public Profesor(String nombre) { this.nombre = nombre; } // Constructor sencillo

    public void setDepartamento(Departamento d) {   // Establece vínculo profesor → departamento
        if (this.depto == d) return;                // Sin cambios, salir
        Departamento anterior = this.depto;         // Guarda el antiguo para limpiar relación
        this.depto = d;                             // Asigna el nuevo
        if (anterior != null) anterior.remover(this); // Saca al profesor del anterior depto
        if (d != null) d.agregar(this);             // Se agrega al nuevo depto (si no estaba)
    }

    public String getNombre() { return nombre; }    // Getter nombre
    public Departamento getDepartamento() { return depto; } // Getter depto
}

class Departamento {
    private final String nombre;                    // Identidad del departamento
    private final List<Profesor> profesores = new ArrayList<>(); // Colección de profesores (0..*)

    public Departamento(String nombre) { this.nombre = nombre; } // Constructor

    public void agregar(Profesor p) {               // Vincula departamento ↔ profesor
        if (!profesores.contains(p)) {              // Evita duplicados
            profesores.add(p);                      // Añade al listado
            if (p.getDepartamento() != this) {      // Si el profesor aún no apunta a este depto
                p.setDepartamento(this);            // Completa relación desde Profesor
            }
        }
    }

    void remover(Profesor p) {                      // Rompe el vínculo desde el lado depto
        profesores.remove(p);                       // Quita del listado
        if (p.getDepartamento() == this) {          // Si el profesor aún apunta a este depto
            // No reasignamos aquí para evitar bucles; setDepartamento ya limpia el otro lado.
        }
    }

    public List<Profesor> getProfesores() {         // Exponer vista de solo lectura
        return List.copyOf(profesores);             // Protege la colección interna
    }

    public String getNombre() { return nombre; }    // Getter nombre
}
