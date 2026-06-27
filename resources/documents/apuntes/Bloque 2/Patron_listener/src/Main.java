/**
 * Demostración del patrón Listener.
 * Objetivo
 *
 * Simular una situación donde:
 *
 * Un Sensor de temperatura notifica cambios.
 *
 * Uno o varios Escuchadores (listeners) reaccionan cuando cambia la temperatura.
 */
public class Main {
    public static void main(String[] args) {
        TemperatureSensor sensor = new TemperatureSensor();

        // Registrar oyentes (listeners)
        sensor.addListener(event -> {
            System.out.println(">> Alerta! Temperatura actual: " + event.getNuevaTemperatura() + "°C");
        });

        sensor.addListener(event -> {
            if (event.getNuevaTemperatura() > 30) {
                System.out.println("Advertencia: Temperatura demasiado alta!");
            } else if (event.getNuevaTemperatura() < 10) {
                System.out.println("Advertencia: Temperatura demasiado baja!");
            }
        });

        // Simular lecturas del sensor
        sensor.setTemperatura(25.5);
        sensor.setTemperatura(35.2);
        sensor.setTemperatura(5.8);
    }
}
