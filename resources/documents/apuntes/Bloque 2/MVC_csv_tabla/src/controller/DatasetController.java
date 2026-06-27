package controller;

import model.DatasetModel;
import model.StatsModel;
import view.DatasetView;

import javax.swing.*;
import java.io.File;
import java.util.List;
import java.util.Map;

/*
 * CONTROLADOR
 *
 * Esta clase conecta el modelo y la vista.
 *
 * Se encarga de:
 * - Responder a los botones.
 * - Pedir al modelo que cargue datos.
 * - Pedir al modelo que calcule estadísticas.
 * - Pedir a la vista que muestre resultados.
 *
 * Es el intermediario del patrón MVC.
 */
public class DatasetController {

    // Modelo que almacena los datos del CSV
    private final DatasetModel datasetModel;

    // Modelo que calcula estadísticas
    private final StatsModel statsModel;

    // Vista gráfica
    private final DatasetView view;

    /*
     * Constructor del controlador.
     * Recibe los modelos y la vista.
     */
    public DatasetController(
            DatasetModel datasetModel,
            StatsModel statsModel,
            DatasetView view
    ) {
        this.datasetModel = datasetModel;
        this.statsModel = statsModel;
        this.view = view;

        initController();
    }

    /*
     * Asocia acciones a los botones.
     */
    private void initController() {

        // Cuando se pulsa Cargar CSV, se ejecuta loadCSV()
        view.getLoadButton().addActionListener(e -> loadCSV());

        // Cuando se pulsa Agrupar por provincia, se ejecuta groupByProvince()
        view.getStatsButton().addActionListener(e -> groupByProvince());
    }

    /*
     * Permite seleccionar y cargar un archivo CSV.
     */
    private void loadCSV() {

        JFileChooser chooser = new JFileChooser();

        int option = chooser.showOpenDialog(view);

        // Si el usuario selecciona un archivo
        if (option == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            try {
                // Pedimos al modelo que cargue el CSV
                datasetModel.loadCSV(file.getAbsolutePath());

                // Pedimos a la vista que muestre la tabla
                view.showTable(
                        datasetModel.getHeaders(),
                        datasetModel.getRows()
                );

                // Actualizamos el estado inferior
                view.setStatus(
                        "CSV cargado: "
                                + file.getName()
                                + " | Filas: "
                                + datasetModel.getRows().size()
                );

                view.showMessage("CSV cargado correctamente.");

            } catch (Exception ex) {

                view.showMessage(
                        "Error al cargar CSV: " + ex.getMessage()
                );
            }
        }
    }

    /*
     * Agrupa los datos por provincia y calcula estadísticas
     * para la columna numérica seleccionada.
     */
    private void groupByProvince() {

        // Comprobamos si el CSV está cargado
        if (!datasetModel.isLoaded()) {
            view.showMessage("Primero debes cargar un archivo CSV.");
            return;
        }

        // Columna numérica seleccionada por el usuario
        int valueColumn = view.getSelectedColumnIndex();

        if (valueColumn < 0) {
            view.showMessage("Selecciona una columna numérica.");
            return;
        }

        // Obtenemos las cabeceras del CSV
        String[] headers = datasetModel.getHeaders();

        // Buscamos la columna llamada Provincia
        int provinceColumn = findColumnIndex(headers, "Provincia");

        // Si no existe, mostramos error
        if (provinceColumn == -1) {
            view.showMessage("No existe columna Provincia.");
            return;
        }

        // Agrupamos los valores por provincia
        Map<String, List<Double>> grouped =
                statsModel.groupByProvince(
                        datasetModel.getRows(),
                        provinceColumn,
                        valueColumn
                );

        // Si no hay datos numéricos válidos
        if (grouped.isEmpty()) {
            view.showStats(
                    "No se encontraron valores numéricos válidos para la columna:\n"
                            + view.getSelectedColumnName()
            );
            return;
        }

        // Construimos el texto de resultados
        StringBuilder sb = new StringBuilder();

        sb.append("AGRUPACIÓN POR PROVINCIA\n\n");
        sb.append("Columna analizada: ")
                .append(view.getSelectedColumnName())
                .append("\n\n");

        // Recorremos cada provincia
        for (String province : grouped.keySet()) {

            List<Double> values = grouped.get(province);

            sb.append("Provincia: ")
                    .append(province)
                    .append("\n");

            sb.append("Número de estaciones: ")
                    .append(values.size())
                    .append("\n");

            sb.append("Media: ")
                    .append(String.format("%.3f", statsModel.mean(values)))
                    .append("\n");

            sb.append("Mínimo: ")
                    .append(String.format("%.3f", statsModel.min(values)))
                    .append("\n");

            sb.append("Máximo: ")
                    .append(String.format("%.3f", statsModel.max(values)))
                    .append("\n");

            sb.append("----------------------------------\n");
        }

        // Mostramos el resultado en la vista
        view.showStats(sb.toString());
    }

    /*
     * Busca una columna por nombre dentro del array de cabeceras.
     *
     * Se elimina el BOM por seguridad:
     * replace("\uFEFF", "")
     */
    private int findColumnIndex(String[] headers, String columnName) {

        for (int i = 0; i < headers.length; i++) {

            String header = headers[i]
                    .replace("\uFEFF", "")
                    .trim();

            if (header.equalsIgnoreCase(columnName)) {
                return i;
            }
        }

        return -1;
    }
}