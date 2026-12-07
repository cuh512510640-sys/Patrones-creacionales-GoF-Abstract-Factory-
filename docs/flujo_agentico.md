# Flujo agéntico — Abstract Factory

Este documento describe el flujo de trabajo asistido por inteligencia artificial que se usó para construir el caso de uso y la validación humana que hizo el equipo.

## 1. Objetivo

Construir, con apoyo de un agente de IA, un caso de uso en Java del proyecto personal (**Sistema de Gestión de Soporte Técnico para Laboratorios de Informática**) que aplique el patrón **Abstract Factory**. El caso de uso debe crear familias de objetos relacionados para dos variantes del sistema (laboratorios con Windows y con Linux) y mantener compatibles los productos de cada familia.

## 2. Entradas

| Entrada | Descripción |
|---|---|
| Instrucciones de la actividad | Criterios de aceptación y entregables obligatorios publicados en Classroom |
| SRS v0.1 del proyecto | Requisitos del sistema de soporte técnico (laboratorios, tipos de solicitud, atención) |
| Proyecto anterior (Factory Method) | Misma temática y convenciones, para mantener coherencia y comparar los dos patrones |
| Infografía de referencia | Material adjunto por el docente sobre Abstract Factory |
| Convenciones del equipo | Nombres, variables y mensajes en español; código organizado en carpetas; Java 17 |

## 3. Agentes y herramientas utilizadas

| Herramienta | Uso en el flujo |
|---|---|
| **Claude (asistente de IA, modo agente)** | Análisis del caso de uso, diseño de familias y productos, generación de código, diagramas, infografía y documentación |
| **OpenJDK 21 (javac / java)** | Compilación y ejecución del programa |
| **Graphviz** | Generación del diagrama de clases en SVG |
| **Matplotlib (Python)** | Generación del diagrama de secuencia en SVG y de la infografía PNG |
| **Git / GitHub** | Control de versiones y publicación del repositorio |

## 4. Pasos del flujo

```
[Instrucciones + SRS] → 1. Análisis → 2. Diseño de familias → 3. Código → 4. Ejecución → 5. UML (SVG) → 6. Infografía y documentación → 7. Revisión humana → 8. Publicación
```

1. **Análisis del problema.** Se pidió al agente buscar en el proyecto dos variantes que necesiten objetos que trabajen juntos. Se eligieron los laboratorios con **Windows** y con **Linux**, porque las herramientas de atención remota dependen del sistema operativo.
2. **Diseño de familias y roles.** El agente propuso tres productos abstractos (`ConexionRemota`, `HerramientaDiagnostico`, `ScriptMantenimiento`), la fábrica abstracta `FabricaSoporte`, dos fábricas concretas y el cliente `ServicioAtencionTecnica`. También propuso la interfaz común `ProductoSoporte` para comprobar la compatibilidad por plataforma.
3. **Generación del código.** El agente escribió las clases en `src/main/java/soporte/`, separadas en las carpetas `fabrica`, `producto`, `familia/windows`, `familia/linux` y `cliente`, con comentarios que marcan el rol de cada clase en el patrón.
4. **Ejecución y demostración.** Se compiló con `javac` y se ejecutó `Principal`. La salida muestra las dos familias atendiendo solicitudes con el mismo cliente, y una prueba de compatibilidad en la que mezclar familias lanza `ProductoIncompatibleException`.
5. **Diagramas UML en SVG.** El agente generó `diagrama_clases.svg` (roles del patrón, con las familias agrupadas) y `diagrama_secuencia.svg` (caso de uso con la familia Linux). Se revisaron visualmente y se corrigieron elementos encimados.
6. **Infografía y documentación.** El agente elaboró `infografia_patron.png` y redactó el `README.md`, que incluye la diferencia con Factory Method, y este documento.
7. **Revisión humana** (ver sección 6).
8. **Publicación.** Se inicializó el repositorio Git, se hizo commit y se subió a GitHub; la URL se entregó en Classroom.

## 5. Archivos generados

| Archivo | Contenido |
|---|---|
| `src/main/java/soporte/fabrica/FabricaSoporte.java` | Fábrica abstracta |
| `src/main/java/soporte/producto/*.java` | Productos abstractos, interfaz común, enum `Plataforma` y excepción de incompatibilidad |
| `src/main/java/soporte/familia/windows/*.java` | Fábrica concreta y productos de la familia Windows |
| `src/main/java/soporte/familia/linux/*.java` | Fábrica concreta y productos de la familia Linux |
| `src/main/java/soporte/cliente/ServicioAtencionTecnica.java` | Cliente |
| `src/main/java/soporte/Principal.java` | Demostración ejecutable |
| `pom.xml` | Configuración Maven opcional |
| `README.md` | Documentación principal |
| `docs/uml/diagrama_clases.svg` | Diagrama de clases |
| `docs/uml/diagrama_secuencia.svg` | Diagrama de secuencia |
| `docs/infografia_patron.png` | Infografía: definición, funcionamiento, cuándo usarlo, ventajas y limitaciones |
| `docs/flujo_agentico.md` | Este documento |

## 6. Validación humana

El equipo revisó y aprobó cada resultado del agente antes de publicarlo:

| Punto revisado | Cómo se validó | Resultado |
|---|---|---|
| El caso de uso corresponde al proyecto personal | Se comparó con el SRS v0.1 (laboratorios y atención de solicitudes) | ✅ Aprobado |
| Hay una fábrica abstracta y al menos 2 familias con al menos 2 productos | Revisión del código: 1 fábrica abstracta, 2 familias, 3 productos cada una | ✅ Aprobado |
| El cliente depende solo de interfaces | Revisión de los `import` de `ServicioAtencionTecnica`: no hay clases de Windows ni de Linux | ✅ Aprobado |
| Los productos de cada familia son compatibles | Se ejecutó el programa: las dos familias funcionan y la mezcla de familias se rechaza | ✅ Aprobado |
| Nombres, variables y mensajes en español | Revisión manual de todo el código | ✅ Aprobado |
| El programa se ejecuta | Se compiló y ejecutó con el JDK; la salida coincide con la del README | ✅ Aprobado |
| Diagramas UML coinciden con el código | Se comparó cada clase, método y relación con el código fuente | ✅ Aprobado |
| Infografía | El equipo revisó el contenido y ajustó la redacción | ✅ Aprobado |

**Decisiones tomadas por el equipo (no por el agente):** elegir las variantes Windows y Linux, definir qué herramientas forman cada familia, decidir que mezclar familias produzca un error y aprobar la versión final antes de subirla.
