import java.util.*;

class Estudiante {
    private final String nombre;                    // Identidad del estudiante
    private final List<Curso> cursos = new ArrayList<>(); // Cursos en los que está (0..*)

    public Estudiante(String nombre) { this.nombre = nombre; } // Constructor

    public void inscribir(Curso c) {                // Vincula estudiante ↔ curso
        if (!cursos.contains(c)) {                  // Evita duplicados
            cursos.add(c);                          // Añade curso
            c.agregar(this);                        // Completa relación desde Curso
        }
    }

    public List<Curso> getCursos() { return List.copyOf(cursos); } // Vista inmutable
    public String getNombre() { return nombre; }    // Getter nombre
}

class Curso {
    private final String nombre;                    // Identidad del curso
    private final List<Estudiante> estudiantes = new ArrayList<>(); // Estudiantes (0..*)

    public Curso(String nombre) { this.nombre = nombre; } // Constructor

    public void agregar(Estudiante e) {             // Vincula curso ↔ estudiante
        if (!estudiantes.contains(e)) {             // Evita duplicados
            estudiantes.add(e);                     // Añade estudiante
            e.inscribir(this);                      // Completa relación desde Estudiante
        }
    }

    public List<Estudiante> getEstudiantes() { return List.copyOf(estudiantes); } // Vista inmutable
    public String getNombre() { return nombre; }    // Getter nombre
}
