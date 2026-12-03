package Juego;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Jugador {

    public int posicionX = 304;
    public int posicionY = 400;

    private Image ProfesorParado;
    private Image ProfesorCorre1;
    private Image ProfesorCorre2;
    private Image ProfesorSaltando;
    public Image imagenActual;
    public int velocidadMovimiento = 8; // velocidad por defecto
    private long tiempoFinVelocidadExtra = 0;

    public boolean mirandoDerecha = false;
    public boolean enElAire = false;
    private boolean pasoAlterno = false; // Alternar imagen de correr
    private int vidas = 3;

    private boolean invulnerable = false;
    private long tiempoInvulnerabilidadFin = 0;
    private boolean visible = true; // para parpadear
    private long ultimoCambioParpadeo = 0;
    private final long intervaloParpadeo = 150;
    private int monedas = 0;
    private long tiempoAnimacionMoneda = 0;
    private boolean invulnerablePorAji = false;

    public int getVidas() {
        return vidas;
    }

    public void recibirDanio() {
        if (vidas > 0) {
            vidas--;
        }
    }

    public void setVidas(int vidas) {
        this.vidas = Math.max(0, Math.min(vidas, 3));
    }

    public void ganarVida() {
        if (vidas < 3) {
            vidas++;
        }
    }

    public boolean estaMuerto() {
        return vidas <= 0;
    }

    public Jugador() {
        try {
            ProfesorParado = ImageIO.read(getClass().getResource("/Sprites/Profesor_Parado.png"));
            ProfesorCorre1 = ImageIO.read(getClass().getResource("/Sprites/Profesor_Corriendo_1.png"));
            ProfesorCorre2 = ImageIO.read(getClass().getResource("/Sprites/Profesor_Corriendo_2.png"));
            ProfesorSaltando = ImageIO.read(getClass().getResource("/Sprites/Profesor_Saltando.png"));
            imagenActual = ProfesorParado;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void actualizarImagenMovimiento(boolean corriendo) {
        if (enElAire) {
            imagenActual = ProfesorSaltando;
        } else if (corriendo) {
            pasoAlterno = !pasoAlterno;
            imagenActual = pasoAlterno ? ProfesorCorre1 : ProfesorCorre2;
        } else {
            imagenActual = ProfesorParado;
        }
    }

    public void dibujar(Graphics g, int camaraX, int camaraY) {
        if (!visible) {
            return; // No dibujar si está "invisible" por parpadeo
        }
        Graphics2D g2d = (Graphics2D) g;

        int pantallaX = posicionX - camaraX;
        int pantallaY = posicionY - camaraY;

        int escala = 2;
        int ancho = imagenActual.getWidth(null) / escala;
        int alto = imagenActual.getHeight(null) / escala;

        if (mirandoDerecha) {
            g2d.drawImage(imagenActual, pantallaX + ancho, pantallaY, -ancho, alto, null);
        } else {
            g2d.drawImage(imagenActual, pantallaX, pantallaY, ancho, alto, null);
        }
    }

    public void activarInvulnerabilidad() {
        activarInvulnerabilidad(2000, false);
    }

    public Rectangle getHitbox() {
        int ancho = imagenActual.getWidth(null) / 2;
        int alto = imagenActual.getHeight(null) / 2;
        return new Rectangle(posicionX, posicionY, ancho, alto);
    }

    public void activarInvulnerabilidad(int duracionMilisegundos, boolean porAji) {
        invulnerable = true;
        invulnerablePorAji = porAji;
        visible = true;
        tiempoInvulnerabilidadFin = System.currentTimeMillis() + duracionMilisegundos;
        ultimoCambioParpadeo = System.currentTimeMillis();
    }

    public boolean esInvulnerable() {
        return invulnerable && System.currentTimeMillis() < tiempoInvulnerabilidadFin;
    }

    public void actualizarEstado() {
        long ahora = System.currentTimeMillis();

        // Desactivar invulnerabilidad si se acabó
        if (invulnerable && ahora > tiempoInvulnerabilidadFin) {
            invulnerable = false;
            invulnerablePorAji = false; // <- RESTABLECER
            visible = true;
        } else if (invulnerable && ahora - ultimoCambioParpadeo >= intervaloParpadeo) {
            visible = !visible;
            ultimoCambioParpadeo = ahora;
        }

        // Verificar si ya terminó el efecto de velocidad extra
        if (tiempoFinVelocidadExtra > 0 && ahora > tiempoFinVelocidadExtra) {
            velocidadMovimiento = 8; // restaurar velocidad normal
            tiempoFinVelocidadExtra = 0;
        }
    }

    public void activarVelocidadExtra(int milisegundos) {
        velocidadMovimiento = 15;
        tiempoFinVelocidadExtra = System.currentTimeMillis() + milisegundos;
    }

    public boolean esInvulnerablePorAji() {
        return invulnerable && invulnerablePorAji && System.currentTimeMillis() < tiempoInvulnerabilidadFin;
    }

    public void ganarMoneda() {
        monedas++;
        tiempoAnimacionMoneda = System.currentTimeMillis();
    }

    public int getMonedas() {
        return monedas;
    }

    public long getTiempoUltimaMoneda() {
        return tiempoAnimacionMoneda;
    }

    public void cancelarInvulnerabilidad() {
        invulnerable = false;
        invulnerablePorAji = false;
        visible = true;
    }

    public void restarMonedas(int cantidad) {
        monedas = Math.max(0, monedas - cantidad);
    }

}
