package soporte;

import soporte.cliente.ServicioAtencionTecnica;
import soporte.fabrica.FabricaSoporte;
import soporte.familia.linux.FabricaSoporteLinux;
import soporte.familia.windows.FabricaSoporteWindows;
import soporte.producto.ConexionRemota;
import soporte.producto.HerramientaDiagnostico;
import soporte.producto.ProductoIncompatibleException;

/**
 * Punto de entrada. Demuestra:
 *  1. El uso de las dos familias (Windows y Linux) con el mismo cliente.
 *  2. Que mezclar productos de familias distintas se detecta y se rechaza.
 */
public class Principal {

    public static void main(String[] args) {
        System.out.println("=== Sistema de Gestión de Soporte Técnico - Laboratorios de Informática ===");
        System.out.println("=== Patrón Abstract Factory ===\n");

        // Configuración: cada laboratorio usa la fábrica de su variante
        FabricaSoporte fabricaLab1 = new FabricaSoporteWindows();
        FabricaSoporte fabricaLab5 = new FabricaSoporteLinux();

        // El mismo cliente funciona con ambas familias
        new ServicioAtencionTecnica(fabricaLab1).atenderSolicitud("HW-0001", "LAB-1 / PC-07");
        new ServicioAtencionTecnica(fabricaLab5).atenderSolicitud("RED-0001", "LAB-5 / PC-03");

        // Demostración de compatibilidad: qué pasa si se mezclan familias
        System.out.println("--- Prueba de compatibilidad: mezclar familias (lo que el patrón evita) ---");
        ConexionRemota conexionWindows = fabricaLab1.crearConexion();
        conexionWindows.conectar("LAB-1 / PC-07");
        HerramientaDiagnostico diagnosticoLinux = fabricaLab5.crearDiagnostico();
        try {
            diagnosticoLinux.diagnosticar(conexionWindows);
            System.out.println("  ✘ Error: se permitió una combinación incompatible.");
        } catch (ProductoIncompatibleException e) {
            System.out.println("  ✔ Combinación rechazada: " + e.getMessage());
            System.out.println("  Por eso el cliente pide TODOS los productos a una sola fábrica.");
        }
    }
}
