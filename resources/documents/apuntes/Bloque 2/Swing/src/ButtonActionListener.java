import javax.swing.*;
import java.awt.event.*;

public class ButtonActionListener extends JFrame implements ActionListener {
    JButton button;

    public ButtonActionListener() {
        this.setTitle("Botón de saludo");
        this.setSize(300, 100);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);

        button = new JButton("Saludar");
        button.setBounds(100, 30, 100, 30);
        button.addActionListener(this);

        this.add(button);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "¡Hola mundo!");
    }

    public static void main(String[] args) {
        new ButtonActionListener();
    }
}
