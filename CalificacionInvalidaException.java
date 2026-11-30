// 7. Excepción personalizada para calificaciones inválidas
public class CalificacionInvalidaException extends Exception {
    public CalificacionInvalidaException(String mensaje) {
        super(mensaje);
    }
}