package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/*
 * VISTA
 *
 * Esta clase contiene la interfaz gráfica.
 *
 * Se encarga de:
 * - Mostrar la ventana.
 * - Mostrar la tabla.
 * - Mostrar botones.
 * - Mostrar resultados.
 *
 * No lee CSV.
 * No calcula estadísticas.
 * No decide qué hacer al pulsar botones.
 */
public class DatasetView extends JFrame {

    // Tabla donde se muestran los datos del CSV
    private JTable table;

    // Botón para cargar archivo CSV
    private JButton loadButton;

    // Botón para calcular estadísticas
    private JButton statsButton;

    // Lista desplegable con las columnas del CSV
    private JComboBox<String> columnComboBox;

    // Área de texto donde se muestran los resultados
    private JTextArea statsTextArea;

    // Etiqueta inferior para mostrar mensajes de estado
    private JLabel statusLabel;

    /*
     * Constructor de la vista.
     * Llama al método que crea la interfaz.
     */
    public DatasetView() {
        initComponents();
    }

    /*
     * Crea y organiza todos los componentes gráficos.
     */
    private void initComponents() {

        setTitle("Análisis CSV - Precios EESS");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        table = new JTable();
        loadButton = new JButton("Cargar CSV");
        statsButton = new JButton("Agrupar por provincia");
        columnComboBox = new JComboBox<>();
        statsTextArea = new JTextArea(10, 40);
        statusLabel = new JLabel("Ningún CSV cargado");

        statsTextArea.setEditable(false);

        // Panel superior con botones y selector de columnas
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(loadButton);
        topPanel.add(new JLabel("Columna numérica:"));
        topPanel.add(columnComboBox);
        topPanel.add(statsButton);

        // Scroll para la tabla
        JScrollPane tableScrollPane = new JScrollPane(table);

        // Scroll para el área de estadísticas
        JScrollPane statsScrollPane = new JScrollPane(statsTextArea);

        // Panel inferior que contiene resultados y estado
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(statsScrollPane, BorderLayout.CENTER);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        // Añadimos los paneles a la ventana
        add(topPanel, BorderLayout.NORTH);
        add(tableScrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    /*
     * Muestra los datos del CSV en la tabla.
     */
    public void showTable(String[] headers, List<String[]> rows) {

        // Creamos el modelo de tabla con los nombres de columnas
        DefaultTableModel tableModel = new DefaultTableModel(headers, 0);

        // Añadimos cada fila al modelo
        for (String[] row : rows) {
            tableModel.addRow(row);
        }

        // Asignamos el modelo a la tabla
        table.setModel(tableModel);

        // Cargamos las columnas en el JComboBox
        columnComboBox.removeAllItems();

        for (String header : headers) {
            columnComboBox.addItem(header);
        }
    }

    /*
     * Devuelve el botón de cargar.
     * El controlador lo necesita para asignarle una acción.
     */
    public JButton getLoadButton() {
        return loadButton;
    }

    /*
     * Devuelve el botón de estadísticas.
     */
    public JButton getStatsButton() {
        return statsButton;
    }

    /*
     * Devuelve el índice de la columna seleccionada.
     */
    public int getSelectedColumnIndex() {
        return columnComboBox.getSelectedIndex();
    }

    /*
     * Devuelve el nombre de la columna seleccionada.
     */
    public String getSelectedColumnName() {
        Object selectedItem = columnComboBox.getSelectedItem();

        if (selectedItem == null) {
            return "";
        }

        return selectedItem.toString();
    }

    /*
     * Muestra el texto de resultados.
     */
    public void showStats(String stats) {
        statsTextArea.setText(stats);
    }

    /*
     * Muestra una ventana emergente con un mensaje.
     */
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    /*
     * Cambia el mensaje de estado inferior.
     */
    public void setStatus(String status) {
        statusLabel.setText(status);
    }
}