package excepciones;

public class BeneficioAgotadoException extends GimnasioException {
    public BeneficioAgotadoException(String beneficio) {
        super("El beneficio '" + beneficio + "' ya ha sido completamente utilizado.", "B001");
    }
}
