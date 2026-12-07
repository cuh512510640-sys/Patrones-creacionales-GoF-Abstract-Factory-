package soporte.familia.windows;

import soporte.fabrica.FabricaSoporte;
import soporte.producto.ConexionRemota;
import soporte.producto.HerramientaDiagnostico;
import soporte.producto.ScriptMantenimiento;

/** FÁBRICA CONCRETA 1: crea la familia de productos para laboratorios con Windows. */
public class FabricaSoporteWindows implements FabricaSoporte {

    @Override
    public String obtenerNombreVariante() {
        return "Laboratorios con Windows";
    }

    @Override
    public ConexionRemota crearConexion() {
        return new ConexionEscritorioRemoto();
    }

    @Override
    public HerramientaDiagnostico crearDiagnostico() {
        return new DiagnosticoPowerShell();
    }

    @Override
    public ScriptMantenimiento crearScriptMantenimiento() {
        return new ScriptMantenimientoWindows();
    }
}
