# Badlion Client Remake (Forge 1.8.9)

Mod cliente-only para Minecraft 1.8.9 + Forge 11.15.1.2318 + Java 8. Proyecto fan-made, sin afiliación con Badlion.
Logo, colores y UI son propios (rectángulos + fuente vanilla; no hay assets copiados de nadie ni código de Lunar).

## Estado real (leer primero)
- **El JAR NO está compilado.** En el entorno donde lo generé no hay `javac` ni acceso a los repositorios de Forge/Mojang, así que no pude compilar ni probar nada.
- Lo que sí se verificó: los 31 archivos `.java` pasan un análisis **sintáctico** (parser `javalang`). NO se verificó tipado contra Minecraft/Forge, ni ejecución, ni compatibilidad con GL4ES/Zalith.
- Por eso el proyecto incluye un workflow de GitHub Actions que compila el JAR por ti, desde el navegador del móvil.

## Estructura
```
build.gradle / gradle.properties        ForgeGradle 2.1, MC 1.8.9, mappings stable_22
src/main/java/com/badlionremake/
  BadlionRemake.java   clase @Mod, keybinds (RShift = menú, V = freelook)
  Config.java          guardado en config/badlionremake.properties
  Palette.java         colores + logo propio
  module/              Setting, Module, TextModule + 12 módulos, CpsTracker, ModuleManager
  gui/                 BLButton, menú principal, pausa, carga, Mods, ajustes por módulo, ajustes globales, editor HUD
  event/               ClientHandlers (Forge bus), TickHandlers (FML bus)
src/main/resources/    mcmod.info, pack.mcmeta, shaders/post/motionblur_{0,1,2}.json
```

## Cómo obtener el JAR solo con Android (sin apps extra)
1. Crea cuenta gratis en github.com (navegador del móvil, modo "sitio de escritorio" ayuda).
2. Crea un repositorio nuevo (público o privado).
3. "Add file → Upload files": sube `BadlionClientRemake-source.zip` SIN descomprimir. Commit.
4. "Add file → Create new file": nombre `.github/workflows/build.yml` (escribe las barras para crear carpetas), pega el contenido de `build.yml` entregado. Commit.
5. Pestaña **Actions** → "Build mod" → "Run workflow". Tarda unos minutos.
6. Si termina en verde: pestaña **Releases** → descarga `BadlionClientRemake-1.0.0.jar`.
7. Si falla: abre el job, copia el final del log y pásamelo; lo corregimos. Es probable que haya 1–3 errores de compilación (no pude verificar contra las clases reales de 1.8.9).

## Instalación en el launcher
Copia el `.jar` a la carpeta `mods` de tu instancia 1.8.9-Forge (en Zalith: gestor de archivos de la instancia, o la opción de abrir carpeta de mods). Requiere Forge 11.15.1.2318 instalado en esa instancia.

## Dependencias
Ninguna aparte de Minecraft 1.8.9, Forge 11.15.1.2318 y Java 8. Para compilar (lo hace Actions): JDK 8, Gradle 2.14.1, ForgeGradle 2.1-SNAPSHOT.

## Módulos
FPS, CPS, Keystrokes, Coordinates, Ping, Armor Status, Potion Effects, Direction HUD, Toggle Sprint, Freelook, Custom Crosshair, Motion Blur.
Cada uno: activar/desactivar, ajustes propios, guardado. Los módulos de HUD tienen posición arrastrable (Edit HUD), escala, color, fondo y sombra. Crosshair, Freelook, Motion Blur y Toggle Sprint no tienen posición propia por su naturaleza (Toggle Sprint sí muestra un texto de estado reposicionable).

Uso: RShift abre Mods; en el menú de pausa hay botones Mods / Edit HUD / Settings, así que no necesitas teclado. Freelook: mantener V (o modo Toggle en sus ajustes). Asigna las teclas en los controles del launcher si no tienes teclado.

## Notas técnicas y riesgos conocidos (sin probar)
- Optimización: nada pesado por frame; los textos se calculan 20 veces/s en tick y el draw solo imprime caché. CPS usa buffers circulares sin asignaciones. Solo dibujo de funciones fijas (drawRect, items, fuente).
- Freelook: desvía el movimiento del mouse a la cámara y restaura la rotación real antes de cada tick/frame. Es el punto más delicado; puede requerir ajustes.
- Motion Blur: usa el programa de post-proceso vanilla "phosphor" (GLSL). Es EXPERIMENTAL; en renderizadores sin GLSL post-proceso se desactiva solo tras 3 fallos. No lo doy por viable en GL4ES hasta probarlo.
- Pantalla de carga: se reemplaza la de "Loading terrain". El splash inicial de Forge (arranque del juego) NO se modificó.
- Fuente: se usa la fuente vanilla; no se incluye fuente tipo Roboto.
- Textos de la interfaz en inglés (como el Badlion original).

## Registro de pruebas
| Prueba | Resultado |
|---|---|
| Análisis sintáctico de 31 archivos .java | OK |
| Compilación contra Forge 1.8.9 | NO realizada |
| Ejecución en juego | NO realizada |
| Zalith / GL4ES | NO probado |
