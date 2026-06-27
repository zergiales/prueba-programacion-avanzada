public class ValidadorPassword {

    public boolean esValida(String password) {
        return password.matches("\\d{6}");
    }
}