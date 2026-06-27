import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CheckBoxDemo extends JFrame implements ItemListener {
    JCheckBox redCB;
    JPanel redPanel;

    public CheckBoxDemo() {
        this.setTitle("JCheckBox ejemplo");
        this.setLayout(new FlowLayout());
        this.setSize(300, 150);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        redCB = new JCheckBox("Mostrar rojo");
        redCB.addItemListener(this);

        redPanel = new JPanel();
        redPanel.setBackground(Color.RED);
        redPanel.setPreferredSize(new Dimension(100, 50));
        redPanel.setVisible(false);

        this.add(redCB);
        this.add(redPanel);
        this.setVisible(true);
    }

    public void itemStateChanged(ItemEvent e) {
        redPanel.setVisible(e.getStateChange() == ItemEvent.SELECTED);
    }

    public static void main(String[] args) {
        new CheckBoxDemo();
    }
}
