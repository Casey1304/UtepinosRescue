# Utepinos Rescue

**Un juego de plataformas en Java Swing con una misión: rescatar a tus estudiantes.**

Eres un profesor que debe abrirse paso entre los Agobrixianos hasta llegar al
castillo de Agobrix. Salta sobre los enemigos para ganar monedas, recupera
corazones en la pollería y habla con Nico Grillo para conseguir pistas. Al
final, Agobrix te espera con un reto de preguntas de programación.

[Descargar Utepinos Rescue 1.0 para Windows](https://github.com/Casey1304/UtepinosRescue/releases/tag/v1.0)

![Arte de la pantalla de inicio de Utepinos Rescue](src/imagen/FondoInicio.png)

## Jugar en Windows

1. En la página de la versión 1.0, descarga `UtepinosRescue-Windows-v1.0.zip`.
2. Extrae el ZIP completo y abre la carpeta `UtepinosRescue`.
3. Ejecuta `UtepinosRescue.exe`.

El paquete incluye Java. Como el repositorio es privado, necesitas iniciar
sesión en GitHub con una cuenta que tenga acceso para descargarlo.

## Controles

| Tecla | Acción |
| --- | --- |
| ← / → | Moverse a la izquierda o a la derecha |
| ↑ | Saltar |
| X | Interactuar cuando aparezca la indicación en pantalla |

## Abrir el código en NetBeans

**Requisitos:** Apache NetBeans, JDK 24 o posterior, Git y Git LFS.

```sh
git lfs install
git clone https://github.com/Casey1304/UtepinosRescue.git
cd UtepinosRescue
git lfs pull
```

1. En NetBeans, abre **File → Open Project** y selecciona la carpeta que contiene
   `build.xml`.
2. Comprueba que el proyecto usa un JDK compatible y selecciona **Run Project**.
   La clase principal es `Juego.Inicio`.

Git LFS descarga `MusicaVictoria.wav`, que se almacena aparte por su tamaño.

## Estructura del proyecto

| Ruta | Contenido |
| --- | --- |
| [src/Juego/](src/Juego/) | Código Java y formularios Swing del menú, el nivel, los diálogos y el reto final |
| [src/Sprites/](src/Sprites/) | Personajes, enemigos, fondos e indicadores del juego |
| [src/imagen/](src/imagen/) | Arte de las pantallas y botones |
| [src/Sonidos/](src/Sonidos/) | Música y efectos de sonido en WAV |
| [nbproject/](nbproject/) y [build.xml](build.xml) | Configuración de NetBeans y compilación con Apache Ant |
