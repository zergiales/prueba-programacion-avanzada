import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un sensor de temperatura.
 * Notifica a todos los oyentes registrados cuando cambia la temperatura.
 */
public class TemperatureSensor {
    private final List<TemperatureListener> listeners = new ArrayList<>();
    private double temperaturaActual;

    // Permite registrar oyentes
    public void addListener(TemperatureListener listener) {
        listeners.add(listener);
    }

    // Permite eliminar oyentes
    public void removeListener(TemperatureListener listener) {
        listeners.remove(listener);
    }

    // Cambia la temperatura y notifica a los oyentes
    public void setTemperatura(double nuevaTemp) {
        this.temperaturaActual = nuevaTemp;
        System.out.println("\n[Sensor] Nueva temperatura detectada: " + nuevaTemp + "°C");

        // Notificar a los oyentes
        TemperatureEvent event = new TemperatureEvent(nuevaTemp);
        for (TemperatureListener listener : listeners) {
            listener.onTemperatureChanged(event);
        }
    }
}
