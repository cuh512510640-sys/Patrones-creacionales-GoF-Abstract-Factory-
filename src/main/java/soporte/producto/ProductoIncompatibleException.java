package soporte.producto;

/** Se lanza cuando se intentan combinar productos de familias diferentes. */
public class ProductoIncompatibleException extends RuntimeException {

    public ProductoIncompatibleException(String mensaje) {
        super(mensaje);
    }
}
