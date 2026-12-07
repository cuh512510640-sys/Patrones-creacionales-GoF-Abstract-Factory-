package soporte.cliente;

import soporte.fabrica.FabricaSoporte;
import soporte.producto.ConexionRemota;
import soporte.producto.HerramientaDiagnostico;
import soporte.producto.ScriptMantenimiento;

/**
 * CLIENTE del patrón.
 *
 * Atiende una solicitud de soporte de forma remota. Solo depende de
 * interfaces: {@link FabricaSoporte}, {@link ConexionRemota},
 * {@link HerramientaDiagnostico} y {@link ScriptMantenimiento}.
 * No sabe si trabaja con Windows o con Linux.
 */
public class ServicioAtencionTecnica {

    private final FabricaSoporte fabrica;

    public ServicioAtencionTecnica(FabricaSoporte fabrica) {
        if (fabrica == null) {
            throw new IllegalArgumentException("Se necesita una fábrica de soporte.");
        }
        this.fabrica = fabrica;
    }

    /**
     * Caso de uso: atender una solicitud de soporte en un equipo del laboratorio.
     * Todos los productos salen de la MISMA fábrica, por lo que son compatibles.
     */
    public void atenderSolicitud(String folio, String equipo) {
        System.out.println("--- Atendiendo solicitud " + folio + " | Variante: " + fabrica.obtenerNombreVariante() + " ---");

        ConexionRemota conexion = fabrica.crearConexion();
        HerramientaDiagnostico diagnostico = fabrica.crearDiagnostico();
        ScriptMantenimiento script = fabrica.crearScriptMantenimiento();

        System.out.println("  1) Conexión:      " + conexion.conectar(equipo));
        System.out.println("  2) Diagnóstico:   " + diagnostico.diagnosticar(conexion));
        System.out.println("  3) Mantenimiento: " + script.aplicar(conexion));
        System.out.println("  ✔ Familia compatible: los 3 productos son de plataforma " + conexion.obtenerPlataforma());
        System.out.println("  Solicitud " + folio + " marcada como RESUELTA.\n");
    }
}
