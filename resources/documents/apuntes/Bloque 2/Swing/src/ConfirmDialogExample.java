import javax.swing.*;
import java.awt.event.*;

public class ConfirmDialogExample extends JFrame {
    public ConfirmDialogExample() {
        this.setTitle("Confirmación");
        this.setSize(300, 100);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        JButton quit = new JButton("Salir");

        quit.addActionListener(e -> {
            int n = JOptionPane.showConfirmDialog(this,
                    "¿Estás seguro que quieres salir?", "Salir",
                    JOptionPane.YES_NO_OPTION);
            if (n == JOptionPane.YES_OPTION) System.exit(0);
        });

        this.add(quit);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new ConfirmDialogExample();
    }
}
