# Abstract Factory — Sistema de Gestión de Soporte Técnico

Implementación en Java del patrón de diseño creacional **Abstract Factory (GoF)** aplicado a un caso de uso del proyecto personal de la materia de Ingeniería de Software: el **Sistema de Gestión de Solicitudes de Soporte Técnico para los Laboratorios de Informática** de un centro universitario.

---

## 1. Problema

El centro universitario tiene **dos variantes** de laboratorios:

- **Laboratorios con Windows** (LAB-1 a LAB-4).
- **Laboratorios con Linux** (LAB-5 y LAB-6).

Para atender una solicitud a distancia, el técnico necesita **tres herramientas que trabajan juntas**: una conexión remota, una herramienta de diagnóstico y un script de mantenimiento. Estas herramientas **no se pueden mezclar**: un diagnóstico con comandos de Bash no funciona sobre una sesión de Escritorio Remoto de Windows, y un script `.ps1` no sirve en una sesión SSH de Linux.

Si el código del servicio de atención creara cada herramienta con `new`, quedaría acoplado a las dos plataformas y sería fácil combinar por error herramientas incompatibles.

## 2. Caso de uso: «Atender solicitud de soporte en un equipo del laboratorio»

| Elemento | Descripción |
|---|---|
| Actor | Técnico de soporte |
| Precondición | La solicitud ya está registrada y el laboratorio tiene configurada su variante (Windows o Linux) |
| Flujo principal | 1. El técnico abre la solicitud del equipo afectado. 2. El sistema obtiene la fábrica de la variante del laboratorio. 3. El sistema crea la conexión remota, el diagnóstico y el script de mantenimiento **de la misma familia**. 4. Se conecta al equipo. 5. Ejecuta el diagnóstico. 6. Aplica el mantenimiento. 7. Marca la solicitud como resuelta. |
| Flujo alterno | Si se intenta usar un producto de otra familia, el sistema lanza `ProductoIncompatibleException` y no ejecuta la operación. |
| Postcondición | La solicitud queda resuelta con herramientas compatibles con la plataforma del equipo. |

## 3. Patrón aplicado: Abstract Factory

**Definición:** proporciona una interfaz para crear familias de objetos relacionados o dependientes entre sí, sin especificar sus clases concretas.

### Identificación de roles

| Rol GoF | Clase del proyecto | Carpeta |
|---|---|---|
| **Fábrica abstracta** | `FabricaSoporte` (interfaz) | `fabrica/` |
| **Fábricas concretas** (familias) | `FabricaSoporteWindows`, `FabricaSoporteLinux` | `familia/windows/`, `familia/linux/` |
| **Producto abstracto A** | `ConexionRemota` | `producto/` |
| **Producto abstracto B** | `HerramientaDiagnostico` | `producto/` |
| **Producto abstracto C** | `ScriptMantenimiento` | `producto/` |
| **Productos concretos – familia Windows** | `ConexionEscritorioRemoto`, `DiagnosticoPowerShell`, `ScriptMantenimientoWindows` | `familia/windows/` |
| **Productos concretos – familia Linux** | `ConexionSSH`, `DiagnosticoBash`, `ScriptMantenimientoLinux` | `familia/linux/` |
| **Cliente** | `ServicioAtencionTecnica` | `cliente/` |

### Familias y productos

| Producto | Familia Windows | Familia Linux |
|---|---|---|
| Conexión remota | `ConexionEscritorioRemoto` (RDP) | `ConexionSSH` (SSH) |
| Diagnóstico | `DiagnosticoPowerShell` | `DiagnosticoBash` |
| Mantenimiento | `ScriptMantenimientoWindows` (`.ps1`) | `ScriptMantenimientoLinux` (`.sh`) |

### ¿Cómo se garantiza la compatibilidad?

- Todos los productos implementan `ProductoSoporte`, que indica su `Plataforma` (WINDOWS o LINUX).
- El diagnóstico y el script reciben la `ConexionRemota` y llaman a `verificarCompatibilidad(conexion)`. Si las plataformas no coinciden, se lanza `ProductoIncompatibleException`.
- El cliente pide **todos** los productos a **una sola fábrica**, así que siempre recibe una familia compatible.

### El cliente depende de interfaces

`ServicioAtencionTecnica` solo importa `FabricaSoporte`, `ConexionRemota`, `HerramientaDiagnostico` y `ScriptMantenimiento`. No conoce ninguna clase de Windows ni de Linux. La fábrica concreta se elige una sola vez, en `Principal` (configuración).

### Diferencia entre Abstract Factory y Factory Method

| | Factory Method | Abstract Factory (este proyecto) |
|---|---|---|
| ¿Qué crea? | **Un** producto | Una **familia** de productos relacionados (aquí 3) |
| ¿Cómo lo hace? | Con **herencia**: una subclase sobrescribe un método de fábrica | Con **composición**: el cliente recibe un objeto fábrica con varios métodos de creación |
| Objetivo principal | Que las subclases decidan qué clase concreta instanciar | Que los productos usados juntos sean **compatibles entre sí** |
| Agregar una variante | Nueva subclase del creador | Nueva fábrica concreta + sus productos (el cliente no cambia) |
| Agregar un tipo de producto | Otro creador | Hay que agregar un método a **todas** las fábricas (limitación) |
| Relación | Es un patrón por sí mismo | Cada método `crearXxx()` de una fábrica concreta suele ser un Factory Method |

En el proyecto anterior (Factory Method), `CreadorSolicitudRed` creaba **una** `SolicitudRed`. Aquí, `FabricaSoporteLinux` crea **tres** productos (conexión, diagnóstico y script) que deben funcionar juntos.

## 4. Estructura de carpetas

```
Patrones-creacionales-GoF-Abstract-Factory-/
├── pom.xml                         # Configuración Maven (Java 17), opcional
├── README.md                       # Este documento
├── .gitignore
├── src/main/java/soporte/
│   ├── Principal.java              # Punto de entrada: demuestra ambas familias y la compatibilidad
│   ├── cliente/
│   │   └── ServicioAtencionTecnica.java        # CLIENTE
│   ├── fabrica/
│   │   └── FabricaSoporte.java                 # FÁBRICA ABSTRACTA
│   ├── producto/
│   │   ├── ProductoSoporte.java                # Interfaz común (plataforma y compatibilidad)
│   │   ├── ConexionRemota.java                 # PRODUCTO ABSTRACTO A
│   │   ├── HerramientaDiagnostico.java         # PRODUCTO ABSTRACTO B
│   │   ├── ScriptMantenimiento.java            # PRODUCTO ABSTRACTO C
│   │   ├── Plataforma.java                     # Enum WINDOWS / LINUX
│   │   └── ProductoIncompatibleException.java  # Error al mezclar familias
│   └── familia/
│       ├── windows/
│       │   ├── FabricaSoporteWindows.java      # FÁBRICA CONCRETA 1
│       │   ├── ConexionEscritorioRemoto.java   # Producto concreto A1
│       │   ├── DiagnosticoPowerShell.java      # Producto concreto B1
│       │   └── ScriptMantenimientoWindows.java # Producto concreto C1
│       └── linux/
│           ├── FabricaSoporteLinux.java        # FÁBRICA CONCRETA 2
│           ├── ConexionSSH.java                # Producto concreto A2
│           ├── DiagnosticoBash.java            # Producto concreto B2
│           └── ScriptMantenimientoLinux.java   # Producto concreto C2
└── docs/
    ├── flujo_agentico.md           # Flujo de trabajo asistido por IA
    ├── infografia_patron.png       # Infografía del patrón
    └── uml/
        ├── diagrama_clases.svg     # Diagrama de clases con los roles del patrón
        └── diagrama_secuencia.svg  # Diagrama de secuencia del caso de uso
```

## 5. Requisitos

- **Java JDK 17** o superior (probado con OpenJDK 21).
- Opcional: **Apache Maven 3.8+**. El proyecto no tiene dependencias externas.

## 6. Instrucciones para ejecutar

Clonar el repositorio:

```bash
git clone https://github.com/cuh512510640-sys/Patrones-creacionales-GoF-Abstract-Factory-.git
cd Patrones-creacionales-GoF-Abstract-Factory-
```

**Opción A: solo con el JDK**

Linux / macOS / Git Bash:
```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out soporte.Principal
```

Windows (PowerShell):
```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out soporte.Principal
```

**Opción B: con Maven**
```bash
mvn compile
java -cp target/classes soporte.Principal
```

> En Windows, si los acentos o los símbolos ✔ se ven mal, ejecute antes `chcp 65001`
> o use `java -Dstdout.encoding=UTF-8 -cp out soporte.Principal`.

### Resultado de la ejecución

La salida demuestra **las dos familias** con el mismo cliente y la **compatibilidad**: al final se intenta mezclar un diagnóstico de Linux con una conexión de Windows y el sistema lo rechaza.

```
=== Sistema de Gestión de Soporte Técnico - Laboratorios de Informática ===
=== Patrón Abstract Factory ===

--- Atendiendo solicitud HW-0001 | Variante: Laboratorios con Windows ---
  1) Conexión:      Sesión de Escritorio Remoto abierta con LAB-1 / PC-07 vía RDP (puerto 3389)
  2) Diagnóstico:   PowerShell > Get-ComputerInfo; Test-NetConnection; Get-EventLog -LogName System -Newest 20
      Resultado: disco C: al 92 %, servicio de impresión detenido.
  3) Mantenimiento: mantenimiento_lab.ps1 > Limpiar %TEMP%; Restart-Service Spooler; Windows Update
      Resultado: 3.4 GB liberados, servicio reiniciado, sistema actualizado.
  ✔ Familia compatible: los 3 productos son de plataforma WINDOWS
  Solicitud HW-0001 marcada como RESUELTA.

--- Atendiendo solicitud RED-0001 | Variante: Laboratorios con Linux ---
  1) Conexión:      Sesión SSH abierta con LAB-5 / PC-03 vía SSH (puerto 22)
  2) Diagnóstico:   bash $ df -h; ping -c 4 8.8.8.8; journalctl -p err -n 20
      Resultado: sin respuesta de red, interfaz eth0 desactivada.
  3) Mantenimiento: mantenimiento_lab.sh $ sudo ip link set eth0 up; sudo apt update && sudo apt upgrade -y
      Resultado: red restablecida, 27 paquetes actualizados.
  ✔ Familia compatible: los 3 productos son de plataforma LINUX
  Solicitud RED-0001 marcada como RESUELTA.

--- Prueba de compatibilidad: mezclar familias (lo que el patrón evita) ---
  ✔ Combinación rechazada: DiagnosticoBash (LINUX) no es compatible con ConexionEscritorioRemoto (WINDOWS)
  Por eso el cliente pide TODOS los productos a una sola fábrica.
```

## 7. Diagramas UML

| Diagrama | Archivo |
|---|---|
| Clases (roles del patrón) | [`docs/uml/diagrama_clases.svg`](docs/uml/diagrama_clases.svg) |
| Secuencia del caso de uso | [`docs/uml/diagrama_secuencia.svg`](docs/uml/diagrama_secuencia.svg) |

![Diagrama de clases](docs/uml/diagrama_clases.svg)

![Diagrama de secuencia](docs/uml/diagrama_secuencia.svg)

## 8. Documentación adicional

- [Flujo agéntico](docs/flujo_agentico.md)
- [Infografía del patrón](docs/infografia_patron.png)
