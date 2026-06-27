# Diagrama de clases Estudiante ↔ Curso

```mermaid
classDiagram
class Estudiante {
  - nombre: String
  - cursos: List<Curso>
  + Estudiante(nombre: String)
  + inscribir(c: Curso): void
  + getCursos(): List<Curso>
}
class Curso {
  - nombre: String
  - estudiantes: List<Estudiante>
  + Curso(nombre: String)
  + addEstudiante(e: Estudiante): void
  + getEstudiantes(): List<Estudiante>
}
Estudiante "0..*" -- "0..*" Curso : inscripción
