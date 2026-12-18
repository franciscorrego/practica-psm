# Práctica PSM - Juego del Ahorcado en Java (v1.0 y v1.1)

**Autor:** Francisco Orrego Carrillo  
**Repositorio:** [https://github.com/franciscorrego/practica-psm](https://github.com/franciscorrego/practica-psm)  
**Tablero GitHub Project:** [https://github.com/users/franciscorrego/projects/3](https://github.com/users/franciscorrego/projects/3)  
**Release v1.0:** [https://github.com/franciscorrego/practica-psm/releases/tag/v1.0](https://github.com/franciscorrego/practica-psm/releases/tag/v1.0)  
**Release v1.1:** [https://github.com/franciscorrego/practica-psm/releases/tag/v1.1](https://github.com/franciscorrego/practica-psm/releases/tag/v1.1)  

## Nota metodológica sobre la recogida de métricas (Plan E1)
Siguiendo el procedimiento definido en el Plan de Medición E1, la plantilla **PSP0** de Process Dashboard (`pdash-*.zip`) registra el esfuerzo por fases (`NI-1`) y los defectos (`NI-2`). Dado que la plantilla `PSP0` estándar no incorpora campos editables para el tamaño del producto, las métricas físicas y estructurales (`NI-3`) así como las de flujo y entrega (`NI-4`) se extraen directamente de los archivos `.java` etiquetados en cada release (`v1.0` y `v1.1`) y del historial de GitHub bajo el mismo criterio fijo del plan.

## Incremento 1 — v1.0 (Entrega E2)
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

## Incremento 2 — v1.1 (Entrega E3)
### Funcionalidades añadidas y verificación
- Modo competitivo para dos jugadores con alternancia de roles y ocultación de la palabra secreta (`#6`).
- Marcador al mejor de 5 partidas (gana quien alcanza 3 victorias) gestionado en `Marcador.java` (`#7`).
- Control de letras ya probadas para evitar que repetir una letra consuma intento y visualización del historial de letras (`#8`).
- Verificación de regresión sobre el modo clásico `v1.0` sin incidencias detectadas (`#9`).

### Resumen de métricas consolidadas (v1.1)
- **NI-1 (Esfuerzo y estimación - PSP0):**
  - Esfuerzo planificado: `[H:MM (XXX min)]` | Esfuerzo real: `[H:MM (XXX min)]`
  - Desglose real: `Planning` `[H:MM (XX min)]`, `Design` `[H:MM (XX min)]`, `Code` `[H:MM (XX min)]`, `Compile` `[H:MM (XX min)]`, `Test` `[H:MM (XX min)]`, `Postmortem` `[H:MM (XX min)]`.
- **NI-2 (Defectos - PSP0 y regresión):**
  - Total en Process Dashboard: `[N]` defectos registrados (`[detalle Injected → Removed si aplica]`).
  - Incidencias de regresión sobre `v1.0` (`#9`): `0`.
- **NI-3 (Tamaño estructural - Código fuente `v1.1`):**
  - **LOC efectivas** (líneas físicas no vacías sin comentarios): **318 LOC** (`BancoPalabras.java`: 16, `DibujoAhorcado.java`: 16, `Main.java`: 153, `Marcador.java`: 52, `Partida.java`: 81).
  - **Clases:** 5 | **Métodos:** 28 (31 incluyendo los 3 constructores).
- **NI-4 (Progreso y entrega - GitHub):**
  - Milestone `E3 Entrega version 1.1 y mediciones`: issues técnicas completadas (`#6`, `#7`, `#8`, `#9` cerradas en `main`). La issue `#10` corresponde a la entrega del fichero JSON final con las mediciones de ambas iteraciones.

## Comparativa estructural (v1.0 vs. v1.1)

| Métrica | v1.0 | v1.1 | Variación |
| :--- | :---: | :---: | :---: |
| **LOC efectivas** | 137 | 318 | +181 (+132,12 %) |
| **Clases** | 4 | 5 | +1 |
| **Métodos** *(sin constructores)* | 12 | 28 | +16 |
| **Media LOC / clase** | 34,25 | 63,60 | +29,35 |
| **Media métodos / clase** | 3,00 | 5,60 | +2,60 |
| **Media LOC / método** | 11,42 | 11,36 | -0,06 |

*Nota:* `Main.java` concentra el 60,2 % del crecimiento (+109 LOC); la creación de `Marcador.java` absorbe el 28,7 % (+52 LOC) y la ampliación de `Partida.java` el 11,0 % (+20 LOC).

## Compilación y ejecución por consola (JDK 17+)
Desde la carpeta raíz del proyecto Java (`ahorcado/`):
```bash
javac -encoding UTF-8 -d bin src/ahorcado/*.java
java -cp bin ahorcado.Main
```

El menú principal permite elegir `1` (contra el sistema, `v1.0`), `2` (dos jugadores al mejor de 5, `v1.1`) o `0` (salir).
