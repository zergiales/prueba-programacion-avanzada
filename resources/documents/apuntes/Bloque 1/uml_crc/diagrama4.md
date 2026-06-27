```mermaid
classDiagram
class Equipo {
  - nombre: String
  - miembros: List<Miembro>
}
class Miembro {
  - nombre: String
}
Equipo "1" -- "2..5" Miembro : formado por
