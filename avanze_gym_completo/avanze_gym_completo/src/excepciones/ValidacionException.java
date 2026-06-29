package excepciones;

public class ValidacionException extends GimnasioException {
    public ValidacionException(String campo, String razon) {
        super("Campo inválido [" + campo + "]: " + razon, "V001");
    }
}
