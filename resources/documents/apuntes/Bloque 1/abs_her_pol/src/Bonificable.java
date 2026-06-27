//Una interfaz define un contrato. Dice:
////cualquier clase que implemente esta interfaz debe tener este método.
////En este caso, solo EmpleadoTiempoCompleto implementa bono:
/// Esto permite añadir comportamiento extra sin obligar a todas las subclases a tenerlo.
/// No todos los empleados tieen bono por eso la interfaz es una buena
/// Se usa cuando queremos expresar una capacidad o comportamiento:
////// “puede calcular bono”
/// “puede imprimir”
/// “puede autenticar”

public interface Bonificable {
    double calcularBono();
}