package Juego;

import javax.swing.*;
import java.awt.*;
import static java.awt.Component.CENTER_ALIGNMENT;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.io.IOException;
import javax.imageio.ImageIO;

public class PanelPolleria extends JPanel {

    private CardLayout layout;
    private JPanel contenedor;
    private PanelDeJuego panelJuego;
    private Image fondoPolleria;
    private JComboBox<String> comboBox;
    private JTextArea mensaje;
    private JButton btnOrdenar;

    private Image corazonesTres, corazonesDos, corazonesUno;
    private Image iconoMoneda;

    private long tiempoUltimaCompra = 0;
    private static final int DURACION_ANIMACION = 500;
    private Image iconoVidas;
    private Image iconoCoins;

    public PanelPolleria(CardLayout layout, JPanel contenedor, PanelDeJuego panelJuego) {
        this.layout = layout;
        this.contenedor = contenedor;
        this.panelJuego = panelJuego;
        setLayout(null);
        setFocusable(true);

        try {
            iconoMoneda = ImageIO.read(getClass().getResource("/sprites/Moneda.png"));
            corazonesTres = ImageIO.read(getClass().getResource("/sprites/TresCorazones.png"));
            corazonesDos = ImageIO.read(getClass().getResource("/sprites/DosCorazones.png"));
            corazonesUno = ImageIO.read(getClass().getResource("/sprites/UnCorazon.png"));
            fondoPolleria = ImageIO.read(getClass().getResource("/sprites/FondoPolleria.png"));
            iconoVidas = ImageIO.read(getClass().getResource("/Sprites/Lives.png"));
            iconoCoins = ImageIO.read(getClass().getResource("/Sprites/Coins.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }

        String[] opciones = {"Pedir:", "Pollo a la brasa", "Ají extra"};
        comboBox = new JComboBox<>(opciones);
        comboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        add(comboBox);

        mensaje = new JTextArea();
        mensaje.setFont(new Font("Arial", Font.BOLD, 13));
        mensaje.setForeground(Color.BLACK);
        mensaje.setOpaque(false);
        mensaje.setLineWrap(true);
        mensaje.setWrapStyleWord(true);
        mensaje.setEditable(false);
        mensaje.setFocusable(false);
        mensaje.setHighlighter(null);
        mensaje.setAlignmentX(CENTER_ALIGNMENT);
        mensaje.setAlignmentY(CENTER_ALIGNMENT);
        add(mensaje);

        comboBox.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String seleccionado = (String) e.getItem();
                switch (seleccionado) {
                    case "Pollo a la brasa" ->
                        mensaje.setText("¡Este rico pollo a la brasa te devuelve un corazón! Solo por 3 solcitos, ¡ñam ñam!");
                    case "Ají extra" ->
                        mensaje.setText("¡Ají picantón activado! Invulnerable y veloz por 5 seg. Solo cuesta 5 solcitos.");
                    default ->
                        mensaje.setText("");
                }
            }
        });

        btnOrdenar = new JButton("Ordenar");
        btnOrdenar.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnOrdenar);

        btnOrdenar.addActionListener((ActionEvent e) -> {
            String seleccionado = (String) comboBox.getSelectedItem();

            if (seleccionado.equals("Pollo a la brasa") || seleccionado.equals("Ají extra")) {
                int costo = seleccionado.equals("Pollo a la brasa") ? 3 : 5;

                if (panelJuego.jugador.getMonedas() < costo) {
                    mensaje.setText("No tienes suficientes soles. Necesitas " + costo + ".");
                    return;
                }

                int confirmacion = JOptionPane.showConfirmDialog(
                        this,
                        "¿Comprar " + seleccionado + " por " + costo + " soles?",
                        "Confirmar compra",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirmacion == JOptionPane.YES_OPTION) {
                    tiempoUltimaCompra = System.currentTimeMillis(); // activar animación

                    if (seleccionado.equals("Pollo a la brasa")) {
                        if (panelJuego.jugador.getVidas() < 3) {
                            panelJuego.jugador.restarMonedas(costo);
                            panelJuego.jugador.ganarVida();
                            mensaje.setText("¡Has recuperado un corazón!️");
                            GestorMusica.pausarTemporalmenteYReanudar("/sonidos/RecibirObjeto.wav", 2000);
                            repaint();
                        } else {
                            mensaje.setText("¡Ya tienes todas tus vidas!");
                        }
                    }

                    if (seleccionado.equals("Ají extra")) {
                        panelJuego.jugador.restarMonedas(costo);
                        repaint();
                        layout.show(contenedor, "juego");
                        panelJuego.requestFocusInWindow();
                        panelJuego.jugador.activarInvulnerabilidad(5000, true);
                        panelJuego.jugador.activarVelocidadExtra(5000);
                        GestorMusica.detener();
                        GestorMusica.reproducir("/sonidos/MusicaAji.wav", false);

                        new Thread(() -> {
                            try {
                                Thread.sleep(5000);
                                GestorMusica.reproducir("/sonidos/MusicaFondo.wav", true);
                            } catch (InterruptedException ex) {
                                ex.printStackTrace();
                            }
                        }).start();
                    }

                    repaint();
                }
            } else {
                mensaje.setText("Selecciona un producto antes de ordenar.");
            }
        });

        try {
            ImageIcon iconoVolver = new ImageIcon(getClass().getResource("/imagen/BotonVolver.png"));
            JButton btnVolver = new JButton(iconoVolver);
            btnVolver.setBounds(600, 500, 142, 59);
            btnVolver.setBorderPainted(false);
            btnVolver.setContentAreaFilled(false);
            btnVolver.setFocusPainted(false);
            btnVolver.setOpaque(false);
            add(btnVolver);

            btnVolver.addActionListener((ActionEvent e) -> {
                panelJuego.reiniciarEnemigos();
                layout.show(contenedor, "juego");
                panelJuego.requestFocusInWindow();
                panelJuego.jugador.cancelarInvulnerabilidad();
                GestorMusica.detener();
                GestorMusica.reproducir("/sonidos/MusicaFondo.wav", true);
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Image obtenerSpriteCorazones(int vidas) {
        return switch (vidas) {
            case 3 ->
                corazonesTres;
            case 2 ->
                corazonesDos;
            case 1 ->
                corazonesUno;
            default ->
                null;
        };
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (fondoPolleria != null) {
            g.drawImage(fondoPolleria, 0, 0, 800, 600, null);
        }

        int ancho = 250;
        int alto = 200;
        int x = 800 - ancho - 30;
        int y = 130;

        g.setColor(new Color(255, 255, 255, 230));
        g.fillRoundRect(x, y, ancho, alto, 20, 20);
        g.setColor(Color.DARK_GRAY);
        g.drawRoundRect(x, y, ancho, alto, 20, 20);

        comboBox.setBounds(x + 20, y + 20, ancho - 40, 25);
        btnOrdenar.setBounds(x + 20, y + 55, ancho - 40, 25);
        mensaje.setBounds(x + 20, y + 90, ancho - 40, alto - 100);

        int livesIconWidth = 70;
        int livesIconHeight = 14;

        int livesDrawWidth = 120;
        int livesDrawHeight = (livesDrawWidth * livesIconHeight) / livesIconWidth;

        int livesX = getWidth() - livesDrawWidth - 30;
        int livesY = 10;

        if (iconoVidas != null) {
            g.drawImage(iconoVidas, livesX, livesY, livesDrawWidth, livesDrawHeight, null);
        }

        // --- DIBUJAR CORAZONES ---
        Image corazones = obtenerSpriteCorazones(panelJuego.jugador.getVidas());
        if (corazones != null) {
            int corazonDrawWidth = 150;
            int corazonDrawHeight = corazonDrawWidth;

            int corazonX = livesX + (livesDrawWidth - corazonDrawWidth) / 2;

            int margenEntre = -40;
            int corazonY = livesY + livesDrawHeight + margenEntre;

            g.drawImage(corazones, corazonX, corazonY, corazonDrawWidth, corazonDrawHeight, null);
        }

        // --- DIBUJAR COINS ---
        int coinsIconWidth = 72;
        int coinsIconHeight = 14;

        int coinsDrawWidth = 100;
        int coinsDrawHeight = (coinsDrawWidth * coinsIconHeight) / coinsIconWidth;

        int coinsX = 20;
        int coinsY = 10;

        if (iconoCoins != null) {
            g.drawImage(iconoCoins, coinsX, coinsY, coinsDrawWidth, coinsDrawHeight, null);
        }

        int monedaDrawWidth = 30;
        int monedaDrawHeight = monedaDrawWidth;

        int monedaX = coinsX + 10;
        int monedaY = coinsY + coinsDrawHeight + 5;

        if (iconoMoneda != null) {
            g.drawImage(iconoMoneda, monedaX, monedaY, monedaDrawWidth, monedaDrawHeight, null);
        }

        // Texto cantidad alineado a la derecha de la moneda
        long ahora = System.currentTimeMillis();
        boolean animando = ahora - tiempoUltimaCompra < DURACION_ANIMACION;
        int tamañoTexto = animando ? 28 : 20;

        g.setFont(new Font("Arial", Font.BOLD, tamañoTexto));
        g.setColor(Color.BLACK);

        int textoX = monedaX + monedaDrawWidth + 10;
        int textoY = monedaY + monedaDrawHeight - 5;

        g.drawString("x " + panelJuego.jugador.getMonedas(), textoX, textoY);

        if (animando) {
            repaint();
        }
    }

}
