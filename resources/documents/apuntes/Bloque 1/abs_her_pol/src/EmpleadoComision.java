public class EmpleadoComision extends Empleado {
    private double ventasRealizadas;
    private double porcentajeComision;

    public EmpleadoComision(String nombre, int id, double ventasRealizadas, double porcentajeComision) {
        super(nombre, id);
        this.ventasRealizadas = ventasRealizadas;
        this.porcentajeComision = porcentajeComision;
    }
//Esto se llama override.
////No es sobrecarga.
//Es sobrescritura, porque estamos redefiniendo un método heredado con la misma firma.
    @Override
    public double calcularSalario() {
        return ventasRealizadas * porcentajeComision;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Empleado por comisión");
        System.out.println("Ventas realizadas: " + ventasRealizadas);
        System.out.println("Porcentaje de comisión: " + porcentajeComision);
    }
}