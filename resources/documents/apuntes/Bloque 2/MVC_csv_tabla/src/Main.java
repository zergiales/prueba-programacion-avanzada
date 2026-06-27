import controller.DatasetController;
import model.DatasetModel;
import model.StatsModel;
import view.DatasetView;

import javax.swing.SwingUtilities;

/*
 * CLASE PRINCIPAL
 *
 * Aquí empieza la ejecución del programa.
 *
 * Se crean:
 * - El modelo de datos.
 * - El modelo de estadísticas.
 * - La vista.
 * - El controlador.
 */
public class Main {

    public static void main(String[] args) {

        /*
         * SwingUtilities.invokeLater asegura que la interfaz gráfica
         * se cree en el hilo correcto de Swing.
         */
        SwingUtilities.invokeLater(() -> {

            // Creamos los modelos
            DatasetModel datasetModel = new DatasetModel();
            StatsModel statsModel = new StatsModel();

            // Creamos la vista
            DatasetView view = new DatasetView();

            // Creamos el controlador, conectando modelo y vista
            new DatasetController(datasetModel, statsModel, view);

            // Mostramos la ventana
            view.setVisible(true);
        });
    }
}