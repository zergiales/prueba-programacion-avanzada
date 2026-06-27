import javax.swing.*;
import java.awt.*;

public class GridLayoutDemo extends JFrame {
    public GridLayoutDemo() {
        this.setTitle("GridLayout");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new GridLayout(3, 2, 10, 10));

        for (int i = 1; i <= 6; i++) {
            this.add(new JButton("Botón " + i));
        }
        this.setVisible(true);
        this.pack();

    }

    public static void main(String[] args) {
        new GridLayoutDemo();
    }
}
