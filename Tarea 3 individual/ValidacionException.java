
/**
 * Excepción personalizada para validaciones de negocio.
 */
public class ValidacionException extends Exception {

    /**
     * Constructor que recibe un mensaje de error.
     * @param mensaje Mensaje descriptivo del error.
     */
    public ValidacionException(String mensaje) {
        super(mensaje);
    }
}
