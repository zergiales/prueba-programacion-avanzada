package model;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
/*
 * MODELO DE DATOS
 *
 * Esta clase se encarga de:
 * - Leer el archivo CSV.
 * - Guardar los nombres de las columnas.
 * - Guardar las filas del dataset.
 *
 * No muestra nada por pantalla.
 * No calcula estadísticas.
 * Solo almacena y proporciona los datos.
 */
public class DatasetModel {
    // Array con los nombres de las columnas del CSV
    private String[] headers;
    private final List<String[]> rows;
    /*
     * Constructor de la clase.
     * Inicializa la lista donde se guardarán las filas.
     */
    public DatasetModel() {
        rows = new ArrayList<>();
    }
    /*
     * Método que carga un archivo CSV desde una ruta.
     *
     * El CSV usado está separado por punto y coma (;).
     * Además, puede contener un carácter invisible BOM al inicio,
     * por eso se elimina con replace("\uFEFF", "").
     */
    public void loadCSV(String filePath) throws IOException {
        // Limpiamos las filas anteriores por si se carga otro CSV
        rows.clear();
        // Abrimos el archivo usando codificación UTF-8
        BufferedReader br = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(filePath),
                        StandardCharsets.UTF_8
                )
        );
        // Leemos la primera línea, que contiene los nombres de columnas
        String line = br.readLine();

        if (line != null) {
            // Eliminamos posible carácter BOM invisible
            line = line.replace("\uFEFF", "");
            // Separamos las columnas usando ;
            headers = line.split(";", -1);
            // Limpiamos espacios en los nombres de columnas
            for (int i = 0; i < headers.length; i++) {
                headers[i] = headers[i].trim();
            }
        }
        // Leemos el resto de líneas, que son los datos

        while ((line = br.readLine()) != null) {
            // Dividimos cada fila por ;
            // El -1 mantiene también campos vacíos
            String[] row = line.split(";", -1);
            // Añadimos la fila a la lista
            rows.add(row);
        }
        // Cerramos el lector
        br.close();
    }
    /*
     * Devuelve todas las filas del CSV.
     */
    public String[] getHeaders() {
        return headers;
    }

    public List<String[]> getRows() {
        return rows;
    }
    /*
     * Indica si ya se ha cargado un CSV correctamente.
     */
    public boolean isLoaded() {
        return headers != null && !rows.isEmpty();
    }
}