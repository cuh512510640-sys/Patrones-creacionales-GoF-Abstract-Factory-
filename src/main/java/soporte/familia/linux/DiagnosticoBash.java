package soporte.familia.linux;

import soporte.producto.ConexionRemota;
import soporte.producto.HerramientaDiagnostico;
import soporte.producto.Plataforma;

/** PRODUCTO CONCRETO B2: diagnóstico con comandos de Bash. */
public class DiagnosticoBash implements HerramientaDiagnostico {

    @Override
    public Plataforma obtenerPlataforma() {
        return Plataforma.LINUX;
    }

    @Override
    public String diagnosticar(ConexionRemota conexion) {
        verificarCompatibilidad(conexion);
        if (!conexion.estaConectada()) {
            throw new IllegalStateException("Primero se debe abrir la conexión remota.");
        }
        return "bash $ df -h; ping -c 4 8.8.8.8; journalctl -p err -n 20"
                + "\n      Resultado: sin respuesta de red, interfaz eth0 desactivada.";
    }
}
