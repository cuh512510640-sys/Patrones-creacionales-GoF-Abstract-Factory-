package soporte.familia.linux;

import soporte.producto.ConexionRemota;
import soporte.producto.Plataforma;
import soporte.producto.ScriptMantenimiento;

/** PRODUCTO CONCRETO C2: script .sh de mantenimiento para Linux. */
public class ScriptMantenimientoLinux implements ScriptMantenimiento {

    @Override
    public Plataforma obtenerPlataforma() {
        return Plataforma.LINUX;
    }

    @Override
    public String aplicar(ConexionRemota conexion) {
        verificarCompatibilidad(conexion);
        return "mantenimiento_lab.sh $ sudo ip link set eth0 up; sudo apt update && sudo apt upgrade -y"
                + "\n      Resultado: red restablecida, 27 paquetes actualizados.";
    }
}
