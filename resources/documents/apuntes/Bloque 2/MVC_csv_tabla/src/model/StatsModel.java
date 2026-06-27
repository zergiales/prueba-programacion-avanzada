package model;

import java.util.*;

/*
 * MODELO DE ESTADÍSTICAS
 *
 * Esta clase contiene la lógica matemática.
 *
 * Se encarga de:
 * - Extraer valores numéricos de una columna.
 * - Calcular media, mínimo, máximo.
 * - Agrupar valores por provincia.
 *
 * No carga archivos.
 * No muestra ventanas.
 */
public class StatsModel {

    /*
     * Cuenta el número total de filas del dataset.
     */
    public int countRows(List<String[]> rows) {
        return rows.size();
    }

    /*
     * Extrae todos los valores numéricos de una columna.
     *
     * En el CSV español, los decimales vienen con coma:
     * 1,529
     *
     * Java necesita punto decimal:
     * 1.529
     *
     * Por eso hacemos replace(",", ".").
     */
    public List<Double> getNumericValues(List<String[]> rows, int columnIndex) {

        List<Double> values = new ArrayList<>();

        for (String[] row : rows) {

            try {
                // Comprobamos que la columna exista en esta fila
                if (columnIndex >= 0 && columnIndex < row.length) {

                    String text = row[columnIndex]
                            .trim()
                            .replace(",", ".");

                    // Si el texto no está vacío, intentamos convertirlo a número
                    if (!text.isEmpty()) {
                        values.add(Double.parseDouble(text));
                    }
                }

            } catch (NumberFormatException ignored) {
                // Si una celda no es numérica, simplemente se ignora
            }
        }

        return values;
    }

    /*
     * Calcula la media de una lista de valores.
     */
    public double mean(List<Double> values) {

        if (values.isEmpty()) {
            return 0;
        }

        double sum = 0;

        for (double value : values) {
            sum += value;
        }

        return sum / values.size();
    }

    /*
     * Calcula el valor mínimo.
     */
    public double min(List<Double> values) {

        if (values.isEmpty()) {
            return 0;
        }

        return Collections.min(values);
    }

    /*
     * Calcula el valor máximo.
     */
    public double max(List<Double> values) {

        if (values.isEmpty()) {
            return 0;
        }

        return Collections.max(values);
    }

    /*
     * Agrupa los precios por provincia.
     *
     * Ejemplo:
     *
     * Madrid -> [1.52, 1.48, 1.61]
     * Sevilla -> [1.55, 1.50]
     *
     * Para ello necesitamos:
     * - provinceColumn: índice de la columna Provincia.
     * - valueColumn: índice de la columna numérica seleccionada.
     */
    public Map<String, List<Double>> groupByProvince(
            List<String[]> rows,
            int provinceColumn,
            int valueColumn
    ) {

        // TreeMap ordena las provincias alfabéticamente
        Map<String, List<Double>> grouped = new TreeMap<>();

        for (String[] row : rows) {

            try {
                // Comprobamos que ambas columnas existan
                if (provinceColumn < row.length && valueColumn < row.length) {

                    // Obtenemos el nombre de la provincia
                    String province = row[provinceColumn].trim();

                    // Obtenemos el valor numérico seleccionado
                    String text = row[valueColumn]
                            .trim()
                            .replace(",", ".");

                    // Solo usamos valores no vacíos
                    if (!province.isEmpty() && !text.isEmpty()) {

                        double value = Double.parseDouble(text);

                        // Si la provincia todavía no existe en el mapa, la creamos
                        grouped.putIfAbsent(province, new ArrayList<>());

                        // Añadimos el precio a la provincia correspondiente
                        grouped.get(province).add(value);
                    }
                }

            } catch (NumberFormatException ignored) {
                // Si el valor no es numérico, se ignora
            }
        }

        return grouped;
    }
}