import java.util.*;

class Persona {
    private final String nombre;                    // Identidad de la persona
    private Coche coche;                            // 0..1: puede ser null si no tiene coche

    public Persona(String nombre) { this.nombre = nombre; } // Constructor

    void setCoche(Coche c) {                        // Asigna coche a la persona
        if (this.coche == c) return;                // Nada que hacer si es el mismo
        this.coche = c;                             // Guarda la referencia
        if (c != null && c.getPropietario() != this) { // Si el coche aún no apunta a esta persona
            c.asignarA(this);                       // Completa relación desde Coche
        }
    }

    public Coche getCoche() { return coche; }       // Getter coche (puede ser null)
    public String getNombre() { return nombre; }    // Getter nombre
}

class Coche {
    private final String matricula;                 // Identidad del coche
    private Persona propietario;                    // Debe existir siempre (1)

    public Coche(String matricula, Persona propietario) { // Constructor exige propietario
        this.matricula = matricula;                 // Guarda matrícula
        asignarA(propietario);                      // Usa método común para mantener consistencia
    }

    public void asignarA(Persona p) {               // Reasigna el coche a otra persona (siempre no-null)
        if (p == null) throw new IllegalArgumentException("El coche debe tener propietario");
        if (this.propietario == p) return;          // Si ya es el propietario, salir
        Persona anterior = this.propietario;        // Guarda el anterior para limpiar vínculo
        this.propietario = p;                       // Asigna nuevo propietario
        if (anterior != null && anterior.getCoche() == this) {
            anterior.setCoche(null);                // El anterior ya no tiene este coche (pasa a 0)
        }
        if (p.getCoche() != this) {                 // Si la persona no apunta aún a este coche
            p.setCoche(this);                       // Completa relación desde Persona
        }
    }

    public Persona getPropietario() { return propietario; } // Getter propietario (nunca null)
    public String getMatricula() { return matricula; }      // Getter matrícula
}
