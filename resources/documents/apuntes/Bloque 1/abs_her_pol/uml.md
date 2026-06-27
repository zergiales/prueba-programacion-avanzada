```mermaid
classDiagram

class Empleado {
    <<abstract>>
    #String nombre
    #int id
    +Empleado(String nombre, int id)
    +getNombre() String
    +getId() int
    +calcularSalario() double
    +mostrarInformacion() void
}

class Bonificable {
    <<interface>>
    +calcularBono() double
}

class EmpleadoTiempoCompleto {
    -double salarioMensual
    +EmpleadoTiempoCompleto(String nombre, int id, double salarioMensual)
    +calcularSalario() double
    +calcularBono() double
    +mostrarInformacion() void
}

class EmpleadoPorHoras {
    -int horasTrabajadas
    -double tarifaPorHora
    +EmpleadoPorHoras(String nombre, int id, int horasTrabajadas, double tarifaPorHora)
    +calcularSalario() double
    +mostrarInformacion() void
}

Empleado <|-- EmpleadoTiempoCompleto
Empleado <|-- EmpleadoPorHoras
Bonificable <|.. EmpleadoTiempoCompleto
```