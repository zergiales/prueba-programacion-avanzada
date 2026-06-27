public class EmpleadoTiempoCompleto extends Empleado implements Bonificable {
    private double salarioMensual;

    public EmpleadoTiempoCompleto(String nombre, int id, double salarioMensual) {
        super(nombre, id);
        this.salarioMensual = salarioMensual;
    }

    @Override
    public double calcularSalario() {
        return salarioMensual;
    }

    @Override
    public double calcularBono() {
        return salarioMensual * 0.10; // 10% de bono
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Tiempo Completo");
        System.out.println("Salario mensual: " + salarioMensual);
    }
}