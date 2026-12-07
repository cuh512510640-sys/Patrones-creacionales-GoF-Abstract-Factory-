package soporte.familia.windows;

import soporte.producto.ConexionRemota;
import soporte.producto.Plataforma;
import soporte.producto.ScriptMantenimiento;

/** PRODUCTO CONCRETO C1: script .ps1 de mantenimiento para Windows. */
public class ScriptMantenimientoWindows implements ScriptMantenimiento {

    @Override
    public Plataforma obtenerPlataforma() {
        return Plataforma.WINDOWS;
    }

    @Override
    public String aplicar(ConexionRemota conexion) {
        verificarCompatibilidad(conexion);
        return "mantenimiento_lab.ps1 > Limpiar %TEMP%; Restart-Service Spooler; Windows Update"
                + "\n      Resultado: 3.4 GB liberados, servicio reiniciado, sistema actualizado.";
    }
}
