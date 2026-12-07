package soporte.producto;

/**
 * Comportamiento común de todos los productos de soporte.
 * Permite verificar que dos productos pertenecen a la misma familia.
 */
public interface ProductoSoporte {

    /** Plataforma (familia) a la que pertenece el producto. */
    Plataforma obtenerPlataforma();

    /**
     * Verifica que otro producto sea compatible (misma familia).
     *
     * @throws ProductoIncompatibleException si pertenecen a familias distintas
     */
    default void verificarCompatibilidad(ProductoSoporte otro) {
        if (otro.obtenerPlataforma() != obtenerPlataforma()) {
            throw new ProductoIncompatibleException(String.format(
                    "%s (%s) no es compatible con %s (%s)",
                    getClass().getSimpleName(), obtenerPlataforma(),
                    otro.getClass().getSimpleName(), otro.obtenerPlataforma()));
        }
    }
}
