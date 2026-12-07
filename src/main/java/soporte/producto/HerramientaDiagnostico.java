package soporte.producto;

/**
 * PRODUCTO ABSTRACTO B: herramienta para diagnosticar la falla.
 * Solo funciona sobre una conexión de su misma familia.
 */
public interface HerramientaDiagnostico extends ProductoSoporte {

    /** Ejecuta el diagnóstico usando la conexión remota y devuelve el resultado. */
    String diagnosticar(ConexionRemota conexion);
}
