package Juego;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;

public class PantallaGameOver extends JPanel {

    private CardLayout layout;
    private JPanel contenedor;
    private Inicio inicio;

    private Image imagenFondo;
    private Image imagenBoton;

    public PantallaGameOver(CardLayout layout, JPanel contenedor, Inicio inicio) {
        this.layout = layout;
        this.contenedor = contenedor;
        this.inicio = inicio;

        setLayout(null);
        setBackground(Color.BLACK);

        try {
            imagenFondo = ImageIO.read(getClass().getResource("/imagen/YouLose.png"));
            imagenBoton = ImageIO.read(getClass().getResource("/imagen/BotonReiniciar.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        JButton botonReintentar = new JButton();
        botonReintentar.setContentAreaFilled(false);
        botonReintentar.setBorderPainted(false);
        botonReintentar.setFocusPainted(false);

        if (imagenBoton != null) {
            botonReintentar.setIcon(new ImageIcon(imagenBoton));
            botonReintentar.setSize(imagenBoton.getWidth(null), imagenBoton.getHeight(null));
        } else {
            botonReintentar.setText("Reintentar");
            botonReintentar.setSize(200, 50);
        }

        int panelWidth = 800;
        int imgHeight = imagenFondo != null ? 400 : 400;
        int botonWidth = botonReintentar.getWidth();
        int botonHeight = botonReintentar.getHeight();
        int botonX = (panelWidth - botonWidth) / 2;
        int botonY = imgHeight + 50;

        botonReintentar.setLocation(botonX, botonY);

        botonReintentar.addActionListener((ActionEvent e) -> {
            inicio.reiniciarJuegoDesdeCero();
        });

        add(botonReintentar);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (imagenFondo != null) {
            int imgWidth = imagenFondo.getWidth(null);
            int imgHeight = imagenFondo.getHeight(null);
            int x = (getWidth() - imgWidth) / 2;
            g.drawImage(imagenFondo, x, 0, imgWidth, imgHeight, null);
        }
    }
}

