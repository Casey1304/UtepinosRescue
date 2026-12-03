package Juego;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.sound.sampled.*;

public class EnemigoBasico {

    public int x, y;
    private Image spriteNormal;
    private Image spriteAplastado;
    private boolean aplastado = false;
    private long tiempoAplastado = 0;
    private final double velocidad;

    private final int duracionVisibleAplastado = 500;

    private double escala;

    private int anchoEscalado;
    private int altoEscalado;

    private boolean eliminado = false;
    private boolean eliminadoPorAji = false;

    public EnemigoBasico(int x, int y, double escala, double velocidad) {
        this.x = x;
        this.y = y;
        this.escala = escala;
        this.velocidad = velocidad;

        try {
            spriteNormal = ImageIO.read(getClass().getResource("/sprites/EnemigoBasico.png"));
            spriteAplastado = ImageIO.read(getClass().getResource("/sprites/EnemigoBasicoAplastado.png"));

            anchoEscalado = (int) (spriteNormal.getWidth(null) * escala);
            altoEscalado = (int) (spriteNormal.getHeight(null) * escala);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void actualizar() {
        if (eliminado) {
            return;
        }

        if (!aplastado) {
            x -= velocidad;
        } else if (System.currentTimeMillis() - tiempoAplastado > duracionVisibleAplastado) {
            eliminado = true;
        }
    }

    public void dibujar(Graphics g, int camaraX, int camaraY) {
        if (eliminado) {
            return;
        }

        Image sprite = aplastado ? spriteAplastado : spriteNormal;
        g.drawImage(sprite, x - camaraX, y - camaraY, anchoEscalado, altoEscalado, null);
    }

    public boolean colisionaCon(Jugador jugador) {
        if (eliminado) {
            return false;
        }

        int jAncho = 32;
        int jAlto = 48;

        return jugador.posicionX < x + anchoEscalado
                && jugador.posicionX + jAncho > x
                && jugador.posicionY < y + altoEscalado
                && jugador.posicionY + jAlto > y;
    }

    public boolean estaAplastado() {
        return aplastado;
    }

    public boolean estaEliminado() {
        return aplastado && (System.currentTimeMillis() - tiempoAplastado > duracionVisibleAplastado);
    }

    public void aplastar() {
        if (!aplastado && !eliminado) {
            aplastado = true;
            tiempoAplastado = System.currentTimeMillis();
            reproducirSonido("/sonidos/SonidoEnemigoAplastado.wav");
        }
    }

    public void aplastarConEfectoAji() {
        if (!aplastado && !eliminado) {
            aplastado = true;
            eliminadoPorAji = true;
            tiempoAplastado = System.currentTimeMillis();
            reproducirSonido("/sonidos/SonidoAjiDerrota.wav");
        }
    }

    private void reproducirSonido(String ruta) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(getClass().getResource(ruta));
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getAlturaEscalada() {
        return altoEscalado;
    }

    public int getAnchoEscalado() {
        return anchoEscalado;
    }

    public Rectangle getHitbox() {
        return new Rectangle(x, y, anchoEscalado, altoEscalado);
    }

    public Rectangle getHitboxSuperior() {
        int altura = altoEscalado / 3;
        return new Rectangle(x, y, anchoEscalado, altura);
    }
}
