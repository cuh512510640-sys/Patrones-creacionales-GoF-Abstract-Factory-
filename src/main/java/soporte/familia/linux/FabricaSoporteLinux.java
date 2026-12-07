package soporte.familia.linux;

import soporte.fabrica.FabricaSoporte;
import soporte.producto.ConexionRemota;
import soporte.producto.HerramientaDiagnostico;
import soporte.producto.ScriptMantenimiento;

/** FÁBRICA CONCRETA 2: crea la familia de productos para laboratorios con Linux. */
public class FabricaSoporteLinux implements FabricaSoporte {

    @Override
    public String obtenerNombreVariante() {
        return "Laboratorios con Linux";
    }

    @Override
    public ConexionRemota crearConexion() {
        return new ConexionSSH();
    }

    @Override
    public HerramientaDiagnostico crearDiagnostico() {
        return new DiagnosticoBash();
    }

    @Override
    public ScriptMantenimiento crearScriptMantenimiento() {
        return new ScriptMantenimientoLinux();
    }
}
