import javax.swing.*;
import java.awt.event.*;

public class MenuBarDemo extends JFrame implements ActionListener {
    public MenuBarDemo() {
        this.setTitle("Menú");
        this.setSize(300, 150);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Archivo");
        JMenuItem salir = new JMenuItem("Salir");
        salir.addActionListener(this);

        menu.add(salir);
        menuBar.add(menu);
        this.setJMenuBar(menuBar);

        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Salir")) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new MenuBarDemo();
    }
}
