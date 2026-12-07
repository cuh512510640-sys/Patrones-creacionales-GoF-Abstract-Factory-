package soporte.familia.windows;

import soporte.producto.ConexionRemota;
import soporte.producto.Plataforma;

/** PRODUCTO CONCRETO A1: conexión por Escritorio Remoto (RDP) a equipos Windows. */
public class ConexionEscritorioRemoto implements ConexionRemota {

    private String equipoConectado;

    @Override
    public Plataforma obtenerPlataforma() {
        return Plataforma.WINDOWS;
    }

    @Override
    public String obtenerProtocolo() {
        return "RDP (puerto 3389)";
    }

    @Override
    public String conectar(String equipo) {
        this.equipoConectado = equipo;
        return "Sesión de Escritorio Remoto abierta con " + equipo + " vía " + obtenerProtocolo();
    }

    @Override
    public boolean estaConectada() {
        return equipoConectado != null;
    }
}
