public class Reponedor extends Empleado {
    private double salarioFijo;

    public Reponedor(String nombre, double salarioFijo) {
        super(nombre);
        this.salarioFijo = salarioFijo;
    }

    @Override
    public double calcularSalario() {
        return salarioFijo;
    }
}