```mermaid
classDiagram
class Persona {
  - nombre: String
  - pasaporte: Pasaporte
}
class Pasaporte {
  - numero: String
}
Persona "1" -- "1" Pasaporte : tiene
