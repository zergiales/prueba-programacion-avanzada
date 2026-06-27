public class Main {
    public static void main(String[] args) {

        // ================================
        // CREACIÓN DE OBJETOS (POLIMORFISMO)
        // ================================
//Esto es clave:
////Variable tipo Empleado
//Objeto real: EmpleadoTiempoCompleto
////✔ Permite tratar todos los empleados de forma uniforme
        Empleado e1 = new EmpleadoTiempoCompleto("Ana", 101, 3000);
        Empleado e2 = new EmpleadoPorHoras("Luis", 102, 80, 20);
        Empleado e3 = new EmpleadoTiempoCompleto("Marta", 103, 4500);
        Empleado e4 = new EmpleadoComision("Carlos", 104, 10000, 0.08);

        // ================================
        // ARRAY DE EMPLEADOS (POLIMORFISMO)
        // ================================

        Empleado[] empleados = {e1, e2, e3, e4};

        // ================================
        // RECORRIDO GENERAL
        // ================================

        for (Empleado e : empleados) {

            System.out.println("=================================");

            // Método heredado
            e.mostrarInformacion();

            // Método polimórfico
            double salario = e.calcularSalario();//Java decide en tiempo de ejecución
            // qué método ejecutar No necesitas if por tipo de empleado

            System.out.println("Salario: " + salario);

            // ================================
            // USO DE INTERFAZ (BONO)
            // ================================

            if (e instanceof Bonificable) {
                Bonificable b = (Bonificable) e;
                System.out.println("Bono: " + b.calcularBono());
            } else {
                System.out.println("Este empleado no tiene bono");
            }
        }

        // ================================
        // EJEMPLO CLARO DE POLIMORFISMO
        // ================================

        System.out.println("\n===== DEMOSTRACIÓN DE POLIMORFISMO =====");

        Empleado emp;

        emp = new EmpleadoTiempoCompleto("Laura", 200, 3500);
        System.out.println("Salario Laura: " + emp.calcularSalario());

        emp = new EmpleadoPorHoras("Pedro", 201, 60, 18);
        System.out.println("Salario Pedro: " + emp.calcularSalario());

        emp = new EmpleadoComision("Sofía", 202, 8000, 0.1);
        System.out.println("Salario Sofía: " + emp.calcularSalario());
    }
}