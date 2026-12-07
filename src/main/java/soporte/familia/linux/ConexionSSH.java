package soporte.familia.linux;

import soporte.producto.ConexionRemota;
import soporte.producto.Plataforma;

/** PRODUCTO CONCRETO A2: conexión por SSH a equipos Linux. */
public class ConexionSSH implements ConexionRemota {

    private String equipoConectado;

    @Override
    public Plataforma obtenerPlataforma() {
        return Plataforma.LINUX;
    }

    @Override
    public String obtenerProtocolo() {
        return "SSH (puerto 22)";
    }

    @Override
    public String conectar(String equipo) {
        this.equipoConectado = equipo;
        return "Sesión SSH abierta con " + equipo + " vía " + obtenerProtocolo();
    }

    @Override
    public boolean estaConectada() {
        return equipoConectado != null;
    }
}
