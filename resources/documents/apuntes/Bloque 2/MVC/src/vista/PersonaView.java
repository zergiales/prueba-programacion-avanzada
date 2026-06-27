package vista;

import javax.swing.*;
/*Declara la clase PersonaView, que hereda de JFrame. Esto significa que es una ventana principal Swing.*/
public class PersonaView extends JFrame {
    private JTextField nombreField = new JTextField(10);
    private JTextField edadField = new JTextField(3);
    private JButton mostrarButton = new JButton("Mostrar");

/*Constructor de la clase PersonaView. Se ejecuta al crear la ventana.
Dentro, se configura toda la interfaz gráfica.*/
    public PersonaView() {
        setTitle("Vista Persona");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.add(new JLabel("Nombre:"));
        panel.add(nombreField);
        panel.add(new JLabel("Edad:"));
        panel.add(edadField);
        panel.add(mostrarButton);
        add(panel);
        pack();
        setVisible(true);
    }
/*Getters Devuelve el texto ingresado en el campo de nombre.*/
    public String getNombre() {
        return nombreField.getText();
    }
/*Convierte y devuelve el valor numérico ingresado en el campo de edad.
Si el texto no es un número, lanzará una excepción.*/
    public int getEdad() {
        return Integer.parseInt(edadField.getText());
    }
/*Devuelve el botón. Esto permite al controlador añadirle un ActionListener.*/
    public JButton getMostrarButton() {
        return mostrarButton;
    }
/*Muestra un mensaje emergente (ventana popup) con el texto indicado.
Se usa para mostrar resultados o errores.*/
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
}
