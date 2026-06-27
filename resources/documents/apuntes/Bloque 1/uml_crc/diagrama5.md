```mermaid
classDiagram
class Persona {
  - nombre: String
}
class Coche {
  - matricula: String
}
Persona "0..1" -- "1" Coche : posee
