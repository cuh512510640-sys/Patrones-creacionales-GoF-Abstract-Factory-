package soporte.producto;

/**
 * PRODUCTO ABSTRACTO A: conexión remota al equipo del laboratorio.
 */
public interface ConexionRemota extends ProductoSoporte {

    /** Protocolo usado (RDP, SSH...). */
    String obtenerProtocolo();

    /** Abre la sesión con el equipo y devuelve un mensaje de estado. */
    String conectar(String equipo);

    /** Indica si ya hay una sesión abierta. */
    boolean estaConectada();
}
