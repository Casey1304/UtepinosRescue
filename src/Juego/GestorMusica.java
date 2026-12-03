package Juego;

import java.io.IOException;
import javax.sound.sampled.*;

public class GestorMusica {

    private static Clip musicaActual;
    private static String pistaActual = null;
    private static String pistaAnterior = null;

    public static void reproducir(String ruta, boolean loop) {
        if (ruta.equals(pistaActual) && estaReproduciendo()) {
            return; // evita reiniciar la misma música
        }
        detener();

        try {
            AudioInputStream audioInput = AudioSystem.getAudioInputStream(GestorMusica.class.getResource(ruta));
            musicaActual = AudioSystem.getClip();
            musicaActual.open(audioInput);
            pistaActual = ruta;

            if (loop) {
                musicaActual.loop(Clip.LOOP_CONTINUOUSLY);
            } else {
                musicaActual.start();
            }

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public static void detener() {
        if (musicaActual != null && musicaActual.isRunning()) {
            musicaActual.stop();
            musicaActual.close();
        }
        musicaActual = null;
        pistaActual = null;
    }

    public static boolean estaReproduciendo() {
        return musicaActual != null && musicaActual.isRunning();
    }

    public static void pausarTemporalmenteYReanudar(String sonidoTemporal, int duracionMs) {
        pistaAnterior = pistaActual;
        detener();

        try {
            AudioInputStream audioInput = AudioSystem.getAudioInputStream(GestorMusica.class.getResource(sonidoTemporal));
            Clip clipTemporal = AudioSystem.getClip();
            clipTemporal.open(audioInput);
            clipTemporal.start();

            // Temporizador para reanudar la música anterior
            new javax.swing.Timer(duracionMs, e -> {
                if (pistaAnterior != null) {
                    reproducir(pistaAnterior, true);
                    pistaAnterior = null;
                }
            }) {
                {
                    setRepeats(false);
                    start();
                }
            };

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
