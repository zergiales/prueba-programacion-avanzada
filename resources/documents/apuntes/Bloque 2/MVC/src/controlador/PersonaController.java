package controlador;

import modelo.Persona;
import vista.PersonaView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*Define la clase PersonaController,
que conecta el modelo con la vista y gestiona los eventos.
 */
public class PersonaController {
    /*Declara los atributos privados:

model: instancia de la clase Persona, donde se guardan y procesan los datos.

view: instancia de la vista (interfaz gráfica).*/
    private Persona model;https://hipatiaeducacion.checkjc.com/loginriva
    private PersonaView view;
/*Constructor que recibe el modelo y la vista.
Los guarda en atributos para poder usarlos desde el controlador.*/
    public PersonaController(Persona model, PersonaView view) {
        this.model = model;
        this.view = view;
/*Agrega un listener al botón "Mostrar" de la vista. Cada vez que se pulsa ese botón,
se ejecutará el bloque de código definido dentro de actionPerformed.*/
        view.getMostrarButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                /*Obtiene la edad ingresada en la vista.
                La agrega al modelo usando agregarEdad().*/
                try {
                    int edad = view.getEdad();
                    model.agregarEdad(edad);
                    /*Crea un StringBuilder para construir el texto del mensaje.
                    Llama a los métodos del modelo (getMinima, getMaxima, getMedia, getMediana, getDesviacionEstandar) para obtener las estadísticas.
                    Usa String.format("%.2f", ...) para limitar los decimales a dos cifras.*/

                    StringBuilder sb = new StringBuilder();
                    sb.append("Edades ingresadas: ").append(model.getEdades()).append("\n");
                    sb.append("Mínima: ").append(model.getMinima()).append("\n");
                    sb.append("Máxima: ").append(model.getMaxima()).append("\n");
                    sb.append("Media: ").append(String.format("%.2f", model.getMedia())).append("\n");
                    sb.append("Mediana: ").append(String.format("%.2f", model.getMediana())).append("\n");
                    sb.append("Desviación estándar: ").append(String.format("%.2f", model.getDesviacionEstandar()));
                    /*Muestra el mensaje con las estadísticas en un
                    popup (JOptionPane) a través del método mostrarMensaje() de la vista.
                     */
                    view.mostrarMensaje(sb.toString());
                } catch (Exception ex) {

                    view.mostrarMensaje("Error: ingrese una edad válida");
                }
            }
        });
    }
}
