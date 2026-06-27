```mermaid
classDiagram
class Departamento {
  - nombre: String
  - profesores: List<Profesor>
}
class Profesor {
  - nombre: String
}
Departamento "1" -- "0..*" Profesor : emplea
