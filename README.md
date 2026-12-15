# Práctica PSM - Juego del Ahorcado en Java (Incremento 1 - v1.0)

**Autor:** Francisco Orrego Carrillo  
**Repositorio:** https://github.com/franciscorrego/practica-psm  
**Tablero GitHub Project:** https://github.com/users/franciscorrego/projects/ (Practica PSM 2026)  
**Release v1.0:** https://github.com/franciscorrego/practica-psm/releases/tag/v1.0  

## Nota metodológica sobre la recogida de métricas (Plan E1)
Siguiendo el procedimiento definido en el Plan de Medición E1, la plantilla **PSP0** de Process Dashboard (`pdash-*.zip`) registra el esfuerzo por fases (`NI-1`) y los defectos (`NI-2`). Dado que la plantilla `PSP0` estándar no incorpora campos editables para el tamaño del producto, las métricas físicas y estructurales (`NI-3`) así como las de flujo y entrega (`NI-4`) se extraen directamente de los archivos `.java` etiquetados en `v1.0` y del historial de GitHub bajo el criterio fijo del plan.

## Resumen de métricas consolidadas (v1.0)
- **NI-1 (Esfuerzo y estimación - PSP0):**
  - Esfuerzo planificado: `5:00` (300 min) | Esfuerzo real: `8:00` (480 min)
  - Desglose real: `Planning` 6:00 (360 min), `Design` 0:11 (11 min), `Code` 1:03 (63 min), `Compile` 0:00 (0 min), `Test` 0:35 (35 min), `Postmortem` 0:11 (11 min).
- **NI-2 (Defectos - PSP0):**
  - Total: `1` defecto registrado (inyectado en `Code` y detectado/eliminado en `Test`).
- **NI-3 (Tamaño estructural - Código fuente `v1.0`):**
  - **LOC efectivas** (líneas físicas no vacías sin comentarios): **137 LOC** (`BancoPalabras.java`: 16, `DibujoAhorcado.java`: 16, `Main.java`: 44, `Partida.java`: 61).
  - **Clases:** 4 | **Métodos:** 12 (14 incluyendo los 2 constructores).
- **NI-4 (Progreso y entrega - GitHub):**
  - Milestone `E2 Entrega version 1.0`: `4/4` issues completadas (`#2`, `#3`, `#4`, `#5`) mediante sus correspondientes Pull Requests fusionados en `main`.

## Compilación y ejecución por consola (JDK 17+)
Desde la carpeta raíz del proyecto Java (`ahorcado/`):
```bash
javac -d bin src/ahorcado/*.java
java -cp bin ahorcado.Main
