# Práctica PSM - Juego del Ahorcado en Java (v1.0 y v1.1)

**Autor:** Francisco Orrego Carrillo  
**Repositorio:** https://github.com/franciscorrego/practica-psm  
**Tablero GitHub Project:** https://github.com/users/franciscorrego/projects/3  
**Release v1.0:** https://github.com/franciscorrego/practica-psm/releases/tag/v1.0  
**Release v1.1:** https://github.com/franciscorrego/practica-psm/releases/tag/v1.1  

## Nota metodológica sobre la recogida de métricas (Plan E1)
Siguiendo el procedimiento definido en el Plan de Medición E1, la plantilla **PSP0** de Process Dashboard (`pdash-*.zip`) registra el esfuerzo por fases (`NI-1`) y los defectos (`NI-2`). Dado que la plantilla `PSP0` estándar no incorpora campos editables para el tamaño del producto, las métricas físicas y estructurales (`NI-3`) así como las de flujo y entrega (`NI-4`) se extraen directamente de los archivos `.java` etiquetados en cada release (`v1.0` y `v1.1`) y del historial de GitHub bajo el mismo criterio fijo del plan.

## Incremento 1 — v1.0 (Entrega E2)
- **NI-1 (Esfuerzo y estimación - PSP0):**
  - Esfuerzo planificado: `5:00` (300 min) | Esfuerzo real: `8:00` (480 min)
  - Error porcentual de estimación: `+60,0 %` firmado (`60,0 %` absoluto; subestimado en `3:00` / 180 min).
  - Desglose real: `Planning` `6:00` (360 min · `75 %`), `Design` `0:11` (11 min · `2,29 %`), `Code` `1:03` (63 min · `13,1 %`), `Compile` `0:00` (0 min · `0 %`), `Test` `0:35` (35 min · `7,29 %`), `Postmortem` `0:11` (11 min · `2,29 %`).
  - Productividad física descriptiva: `17,13 LOC/hora` (137 LOC / 8,00 h).
- **NI-2 (Defectos - PSP0):**
  - Total: `1` defecto registrado (inyectado en `Code` y detectado/eliminado en `Test`; `0` tras desarrollo).
  - Densidad orientativa: `7,30 defectos/KLOC` (con cautela por el tamaño reducido).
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
- **NI-1 (Esfuerzo y estimación - PSP0, cerrado el 18/12/2026):**
  - Esfuerzo planificado: `2:30` (150 min) | Esfuerzo real: `1:21` (81 min)
  - Error porcentual de estimación: `-46,0 %` firmado (`46,0 %` absoluto; sobreestimado en `1:09` / 69 min).
  - Desglose real de `v1.1`: `Planning` `0:10` (10 min · `12,35 %`), `Design` `0:20` (20 min · `24,69 %`), `Code` `0:38` (38 min · `46,91 %`), `Compile` `0:00` (0 min · `0 %`), `Test` `0:12` (12 min · `14,81 %`), `Postmortem` `0:01` (1 min · `1,23 %`).
  - Acumulado proyecto (`To Date` v1.0 + v1.1): `9:21` (561 min) — `Planning` `6:10` (`66,0 %`), `Design` `0:31` (`5,53 %`), `Code` `1:41` (`18,0 %`), `Compile` `0:00` (`0 %`), `Test` `0:47` (`8,38 %`), `Postmortem` `0:12` (`2,14 %`).
  - Productividad física descriptiva: `235,56 LOC/hora` sobre LOC totales (`318 / 1,35 h`) y `134,07 LOC/hora` sobre LOC netas añadidas (`181 / 1,35 h`). Acumulada: `34,01 LOC/hora` (`318 / 9,35 h`).
- **NI-2 (Defectos - PSP0 y regresión):**
  - Total en `v1.1`: `0` defectos registrados en Process Dashboard (`0` inyectados, `0` eliminados, `0` tras desarrollo).
  - Acumulado proyecto (`To Date`): `1` defecto (`Code` → `Test`).
  - Densidad orientativa: `0,00 defectos/KLOC` en `v1.1` (`3,14 defectos/KLOC` acumulada sobre 318 LOC).
  - Incidencias de regresión sobre `v1.0` (`#9`): `0`.
- **NI-3 (Tamaño estructural - Código fuente `v1.1`):**
  - **LOC efectivas** (líneas físicas no vacías sin comentarios): **318 LOC** (`BancoPalabras.java`: 16, `DibujoAhorcado.java`: 16, `Main.java`: 153, `Marcador.java`: 52, `Partida.java`: 81).
  - **Clases:** 5 | **Métodos:** 28 (31 incluyendo los 3 constructores).
- **NI-4 (Progreso y entrega - GitHub):**
  - Milestone `E3 Entrega version 1.1 y mediciones`: issues técnicas completadas (`#6`, `#7`, `#8`, `#9` cerradas en `main`). La issue `#10` queda vinculada a la entrega del fichero JSON final con las mediciones de ambas iteraciones.

## Comparativa v1.0 vs. v1.1

| Métrica | v1.0 | v1.1 | Variación |
| :--- | :---: | :---: | :---: |
| **Esfuerzo planificado** | 5:00 (300 min) | 2:30 (150 min) | -2:30 (-150 min) |
| **Esfuerzo real** | 8:00 (480 min) | 1:21 (81 min) | -6:39 (-399 min) |
| **Error de estimación (firmado)** | +60,0 % | -46,0 % | -106,0 pp |
| **Peso de `Design` (% esfuerzo)** | 2,29 % (11 min) | 24,69 % (20 min) | +22,40 pp |
| **Defectos registrados (PSP0)** | 1 (`Code` → `Test`) | 0 | -1 |
| **LOC efectivas** | 137 | 318 | +181 (+132,12 %) |
| **Clases** | 4 | 5 | +1 |
| **Métodos** *(sin constructores)* | 12 | 28 | +16 |
| **Media LOC / clase** | 34,25 | 63,60 | +29,35 |
| **Media métodos / clase** | 3,00 | 5,60 | +2,60 |
| **Media LOC / método** | 11,42 | 11,36 | -0,06 |

*Nota:* En `v1.1`, `Main.java` concentra el `60,2 %` del crecimiento (+109 LOC); la creación de `Marcador.java` absorbe el `28,7 %` (+52 LOC) y la ampliación de `Partida.java` el `11,0 %` (+20 LOC). El esfuerzo de `v1.1` bajó respecto a `v1.0` porque el plan E1 y la configuración inicial del repositorio ya estaban completados en `Planning` de `v1.0` (`6:00`), mientras que `Design` aumentó su peso relativo (`24,69 %` frente a `2,29 %`). Las cifras de `LOC/hora` y `defectos/KLOC` se incluyen únicamente con carácter descriptivo debido al reducido tamaño del programa.

## Compilación y ejecución por consola (JDK 17+)
Desde la carpeta raíz del proyecto Java (`ahorcado/`):
```bash
javac -encoding UTF-8 -d bin src/ahorcado/*.java
java -cp bin ahorcado.Main
```

El menú principal permite elegir `1` (contra el sistema, `v1.0`), `2` (dos jugadores al mejor de 5, `v1.1`) o `0` (salir).
