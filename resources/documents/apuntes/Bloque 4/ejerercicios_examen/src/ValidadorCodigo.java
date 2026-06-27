public class ValidadorCodigo {

    public boolean codigoValido(String codigo) {
        return codigo != null && codigo.matches("[A-Z]{3}[0-9]{3}");
    }
}