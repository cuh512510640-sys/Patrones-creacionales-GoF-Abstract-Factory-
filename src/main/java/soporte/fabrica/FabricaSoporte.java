package soporte.fabrica;

import soporte.producto.ConexionRemota;
import soporte.producto.HerramientaDiagnostico;
import soporte.producto.ScriptMantenimiento;

/**
 * FÁBRICA ABSTRACTA (rol del patrón Abstract Factory).
 *
 * Declara un método de creación por cada tipo de producto. Cada fábrica
 * concreta crea una FAMILIA completa de productos compatibles entre sí.
 */
public interface FabricaSoporte {

    /** Nombre de la variante del sistema (p. ej. "Laboratorios Windows"). */
    String obtenerNombreVariante();

    ConexionRemota crearConexion();

    HerramientaDiagnostico crearDiagnostico();

    ScriptMantenimiento crearScriptMantenimiento();
}
