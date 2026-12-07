package soporte.producto;

/**
 * PRODUCTO ABSTRACTO C: script de mantenimiento preventivo/correctivo.
 * Solo funciona sobre una conexión de su misma familia.
 */
public interface ScriptMantenimiento extends ProductoSoporte {

    /** Aplica el mantenimiento usando la conexión remota y devuelve el resultado. */
    String aplicar(ConexionRemota conexion);
}
