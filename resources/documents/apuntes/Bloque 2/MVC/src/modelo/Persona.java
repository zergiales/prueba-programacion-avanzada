package modelo;

import java.util.ArrayList;//ArrayList y List: para almacenar las edades
import java.util.Collections;//Collections: para ordenar y buscar valores mínimos/máximos
import java.util.List;




public class Persona {
    private List<Integer> edades = new ArrayList<>();//Declara un atributo edades, que es una lista de enteros. Aquí se guardarán todas las edades ingresadas.



    public Persona() {
        this.edades = new ArrayList<>();//Constructor sin argumentos. Se ejecuta al crear una nueva instancia de Persona y inicializa la lista de edades vacía.
    }
/*Método público que permite añadir una edad a la lista.
       Se llama desde el controlador cada vez que el usuario ingresa una nueva edad.*/
    public void agregarEdad(int edad) {
        edades.add(edad);
    }
/*Devuelve la lista completa de edades almacenadas. Se usa en la vista para
mostrar al usuario las edades ingresadas.*/
    public List<Integer> getEdades() {
        return edades;
    }
/*Calcula y devuelve la edad mínima usando Collections.min().
*/
    public int getMinima() {
        return Collections.min(edades);
    }
/*Calcula y devuelve la edad máxima con Collections.max().*/
    public int getMaxima() {
        return Collections.max(edades);
    }
/*Calcula y devuelve la media (promedio) de las edades:

Convierte la lista a un IntStream.

Usa .average() para calcular el promedio.

orElse(0) evita errores si la lista está vacía (devuelve 0).*/
    public double getMedia() {
        return edades.stream().mapToInt(Integer::intValue).average().orElse(0);
    }

    public double getMediana() {
        List<Integer> copia = new ArrayList<>(edades);
        Collections.sort(copia);
        int n = copia.size();
        if (n % 2 == 0) {
            return (copia.get(n / 2 - 1) + copia.get(n / 2)) / 2.0;
        } else {
            return copia.get(n / 2);
        }
    }

    public double getDesviacionEstandar() {
        double media = getMedia();
        double suma = 0;
        for (int edad : edades) {
            suma += Math.pow(edad - media, 2);
        }
        return edades.size() > 1 ? Math.sqrt(suma / (edades.size() - 1)) : 0;
    }
}
