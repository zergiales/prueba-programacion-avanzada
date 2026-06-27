package modelob.ejercicio2;

import javax.swing.*;

/**
 * Pregunta 2 (Modelo B) - Eventos en Swing CORREGIDO.
 *
 * Errores originales corregidos:
 *  1) Faltaba el ';' en frame.setSize(300, 200)  -> error de compilación.
 *  2) setDefaultCloseOperation estaba DESPUÉS de setVisible; debe ir antes,
 *     y setVisible(true) ha de ser la ÚLTIMA instrucción.
 *  3) La GUI debe construirse en el hilo de eventos (EDT) con
 *     SwingUtilities.invokeLater, porque Swing no es seguro entre hilos.
 */
public class MiVentana {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Ejemplo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JButton boton = new JButton("Haz clic");
            boton.addActionListener(e -> System.out.println("¡Clic!"));
            frame.add(boton);

            frame.setSize(300, 200);
            frame.setVisible(true);
        });
    }
}
