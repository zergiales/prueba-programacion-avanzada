/**
 * Clase que representa un evento de cambio de temperatura.
 */
public class TemperatureEvent {
    private final double nuevaTemperatura;

    public TemperatureEvent(double nuevaTemperatura) {
        this.nuevaTemperatura = nuevaTemperatura;
    }

    public double getNuevaTemperatura() {
        return nuevaTemperatura;
    }
}
