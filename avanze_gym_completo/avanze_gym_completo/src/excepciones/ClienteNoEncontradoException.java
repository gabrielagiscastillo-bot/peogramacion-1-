package excepciones;

public class ClienteNoEncontradoException extends GimnasioException {
    public ClienteNoEncontradoException(String cedula) {
        super("No se encontró ningún cliente con cédula: " + cedula, "C001");
    }
}
