public abstract class Empleado {
    //Protected puede acceder:
    //la misma clase
    //clases del mismo paquete
    //subclases (herencia) aunque estén en otro paquete

    protected String nombre;
    protected int id;

    public Empleado(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getId() {
        return id;
    }

    // Método abstracto: obliga a las subclases a implementarlo
    public abstract double calcularSalario();

    public void mostrarInformacion() {
        System.out.println("Empleado: " + nombre + " | ID: " + id);
    }
}