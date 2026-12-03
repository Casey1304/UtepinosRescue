package Juego;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PersonajeNPC {

    public int posicionX, posicionY;
    private Image imagen;
    public boolean mostrarDialogo = false;
    private int paginaDialogo = 0;

    private final String[] dialogos;

    private int desplazamientoBocadilloX = 0;

    public PersonajeNPC(int x, int y, String rutaSprite, String[] dialogos) {
        this.posicionX = x;
        this.posicionY = y;
        this.dialogos = dialogos;

        if (rutaSprite != null && !rutaSprite.isEmpty()) {
            try {
                imagen = ImageIO.read(getClass().getResource(rutaSprite));
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            imagen = null;
        }
    }

    public void dibujar(Graphics g, int camaraX, int camaraY) {
        if (imagen != null) {
            g.drawImage(imagen, posicionX - camaraX, posicionY - camaraY, 64, 64, null);
        }

        if (mostrarDialogo) {
            String texto = dialogos[paginaDialogo];
            g.setFont(new Font("Arial", Font.PLAIN, 14));
            FontMetrics fm = g.getFontMetrics();

            List<String> lineas = dividirTextoEnLineas(texto, fm, 280);

            int maxAnchoLinea = 0;
            for (String linea : lineas) {
                int ancho = fm.stringWidth(linea);
                if (ancho > maxAnchoLinea) {
                    maxAnchoLinea = ancho;
                }
            }

            int padding = 20;
            int cuadroAncho = maxAnchoLinea + padding * 2;
            int cuadroAlto = lineas.size() * fm.getHeight() + padding * 2;

            int x = posicionX - camaraX - cuadroAncho / 2 + 32 + desplazamientoBocadilloX;
            int y = posicionY - camaraY - cuadroAlto - 40;

            g.setColor(new Color(255, 255, 255, 220));
            g.fillRoundRect(x, y, cuadroAncho, cuadroAlto, 20, 20);

            g.setColor(Color.BLACK);
            g.drawRoundRect(x, y, cuadroAncho, cuadroAlto, 20, 20);

            int textY = y + padding + fm.getAscent();
            for (String linea : lineas) {
                int textWidth = fm.stringWidth(linea);
                int textX = x + (cuadroAncho - textWidth) / 2;
                g.drawString(linea, textX, textY);
                textY += fm.getHeight();
            }
        }
    }

    public void setDesplazamientoBocadilloX(int desplazamiento) {
        this.desplazamientoBocadilloX = desplazamiento;
    }

    private List<String> dividirTextoEnLineas(String texto, FontMetrics fm, int maxAncho) {
        List<String> lineas = new ArrayList<>();
        String[] palabras = texto.split(" ");
        StringBuilder lineaActual = new StringBuilder();

        for (String palabra : palabras) {
            String prueba = lineaActual.length() == 0 ? palabra : lineaActual + " " + palabra;
            if (fm.stringWidth(prueba) > maxAncho) {
                if (lineaActual.length() > 0) {
                    lineas.add(lineaActual.toString());
                }
                lineaActual = new StringBuilder(palabra);
            } else {
                lineaActual = new StringBuilder(prueba);
            }
        }

        if (lineaActual.length() > 0) {
            lineas.add(lineaActual.toString());
        }

        return lineas;
    }

    public void avanzarDialogo() {
        if (paginaDialogo < dialogos.length - 1) {
            paginaDialogo++;
        } else {
            mostrarDialogo = false; // Cierra diálogo al final
            paginaDialogo = 0;      // Reinicia la conversación
        }
    }

    public Rectangle getZonaInteraccion() {
        return new Rectangle(posicionX - 30, posicionY - 30, 60, 60);
    }

    public boolean haTerminadoDialogo() {
        return !mostrarDialogo;
    }
}
