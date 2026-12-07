package soporte.familia.windows;

import soporte.producto.ConexionRemota;
import soporte.producto.HerramientaDiagnostico;
import soporte.producto.Plataforma;

/** PRODUCTO CONCRETO B1: diagnóstico con comandos de PowerShell. */
public class DiagnosticoPowerShell implements HerramientaDiagnostico {

    @Override
    public Plataforma obtenerPlataforma() {
        return Plataforma.WINDOWS;
    }

    @Override
    public String diagnosticar(ConexionRemota conexion) {
        verificarCompatibilidad(conexion);
        if (!conexion.estaConectada()) {
            throw new IllegalStateException("Primero se debe abrir la conexión remota.");
        }
        return "PowerShell > Get-ComputerInfo; Test-NetConnection; Get-EventLog -LogName System -Newest 20"
                + "\n      Resultado: disco C: al 92 %, servicio de impresión detenido.";
    }
}
