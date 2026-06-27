import java.util.*;                           // List no se usa aquí, pero lo dejamos por homogeneidad del set de ejemplos

class Persona {
    private final String nombre;              // Identidad de la persona
    private Pasaporte pasaporte;              // Cada persona tiene exactamente 1 pasaporte (o ninguno mientras no se asigne)

    public Persona(String nombre) {           // Constructor
        this.nombre = nombre;                 // Guarda el nombre
    }

    public void asignarPasaporte(Pasaporte p) {     // Enlaza persona ↔ pasaporte manteniendo consistencia
        if (this.pasaporte == p) return;            // Si ya está enlazado, no hace nada
        if (this.pasaporte != null) {               // Si ya tenía uno
            this.pasaporte.setTitular(null);        // rompe el enlace anterior desde el pasaporte
        }
        this.pasaporte = p;                          // Asigna el nuevo pasaporte
        if (p != null && p.getTitular() != this) {   // Si el pasaporte aún no apunta a esta persona
            p.setTitular(this);                      // completa la relación en el otro extremo
        }
    }

    public Pasaporte getPasaporte() { return pasaporte; } // Getter del vínculo
    public String getNombre() { return nombre; }          // Getter del nombre
}

class Pasaporte {
    private final String numero;                    // Identidad del pasaporte
    private Persona titular;                        // El pasaporte pertenece a una persona (1)

    public Pasaporte(String numero) {               // Constructor
        this.numero = numero;                       // Guarda número
    }

    Persona getTitular() { return titular; }        // Acceso (package-private para simplificar el ejemplo)
    void setTitular(Persona p) {                    // Setter controlado (no público para evitar usos incoherentes)
        if (this.titular == p) return;              // Evita trabajo repetido
        this.titular = p;                           // Asigna nuevo titular
        if (p != null && p.getPasaporte() != this){ // Si la persona no apunta aún a este pasaporte
            p.asignarPasaporte(this);               // Completa relación desde Persona
        }
    }
}
