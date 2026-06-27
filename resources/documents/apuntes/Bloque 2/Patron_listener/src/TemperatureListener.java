/**
 * Interfaz Listener que define el método que se ejecutará
 * cuando ocurra un cambio de temperatura.
 */
public interface TemperatureListener {
    void onTemperatureChanged(TemperatureEvent event);
}
