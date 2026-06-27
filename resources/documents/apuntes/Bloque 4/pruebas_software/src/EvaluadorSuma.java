public class EvaluadorSuma {

    public String evaluar(int a, int b) {
        int suma = a + b;

        if (suma > 10) {
            return "Mayor a 10";
        } else {
            return "10 o menos";
        }
    }
}