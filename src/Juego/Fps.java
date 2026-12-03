package Juego;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;

public class Fps implements Runnable {

    private static final String NOMBRE = "UTEPINOS RESCUE";
    private static Fps instancia;
    private static Thread thread;

    private volatile boolean enFuncionamiento = false;

    private static JFrame ventana;

    private int aps = 0;
    private int fps = 0;

    public Fps(JFrame frame) {
        Fps.ventana = frame;
    }

    public static synchronized void iniciar(JFrame ventana) {
        if (instancia == null) {
            instancia = new Fps(ventana);
            thread = new Thread(instancia, "FPS-Thread");
            instancia.enFuncionamiento = true;
            thread.start();
        } else {
            // Si ya existe, simplemente actualizamos la ventana activa
            instancia.ventana = ventana;

            // Solo si ya hay un hilo corriendo, se detiene
            if (thread != null && thread.isAlive()) {
                detener();
            }

            // Y se reinicia
            thread = new Thread(instancia, "FPS-Thread");
            instancia.enFuncionamiento = true;
            thread.start();
        }
    }

    public static synchronized void detener() {
        if (instancia != null && thread != null && thread.isAlive()) {
            instancia.enFuncionamiento = false;
            try {
                thread.join();
            } catch (InterruptedException ex) {
                Logger.getLogger(Fps.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    private void actualizar() {
        aps++;
    }

    private void mostrar() {
        fps++;
    }

    @Override
    public void run() {
        final int NS_POR_SEGUNDO = 1_000_000_000;
        final int APS_OBJETIVO = 60;
        final double NS_POR_ACTUALIZACION = NS_POR_SEGUNDO / APS_OBJETIVO;

        long referenciaActualizacion = System.nanoTime();
        long referenciaContador = System.nanoTime();

        double delta = 0;

        while (enFuncionamiento) {
            long inicioBucle = System.nanoTime();
            delta += (inicioBucle - referenciaActualizacion) / NS_POR_ACTUALIZACION;
            referenciaActualizacion = inicioBucle;

            while (delta >= 1) {
                actualizar();
                mostrar();
                delta--;
            }

            // Actualizar el título de la ventana con FPS y APS
            if (System.nanoTime() - referenciaContador > NS_POR_SEGUNDO) {
                if (ventana != null) {
                    ventana.setTitle(NOMBRE + " || APS: " + aps + " || FPS: " + fps);
                }
                aps = 0;
                fps = 0;
                referenciaContador = System.nanoTime();
            }

            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
