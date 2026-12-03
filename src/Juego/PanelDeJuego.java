package Juego;

import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.sound.sampled.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class PanelDeJuego extends JPanel {

    private CardLayout cardLayout;
    private JPanel contenedor;
    Jugador jugador;
    double gravedad = 0.5;
    double velocidadY;
    boolean derechaPresionada;
    boolean izquierdaPresionada;
    private Image fondo;
    private Image iconoInteraccion;
    int camaraX = 0;
    int camaraY = 0;
    private PersonajeNPC NicoGrillo;

    private Image corazonesTres;
    private Image corazonesDos;
    private Image corazonesUno;
    private Image corazonesVacios;
    private Image iconoMoneda;

    private List<EnemigoBasico> enemigos = new ArrayList<>();
    private List<PersonajeNPC> personajeNPCList = new ArrayList<>();

    private final int SUELO_Y = 450;
    private final Point POS_POLLERIA = new Point(2405, 450);
    private final int DURACION_ANIMACION_MONEDA = 300;
    private boolean juegoEnPausa = false;
    private boolean yaEntroPolleria = false;
    private boolean volverDesdePolleria = false;
    private boolean teclaXPresionada = false;
    private boolean primerNPCMostrado = false;
    private Image iconoVidas;
    private Image iconoCoins;

    public PanelDeJuego(CardLayout cardLayout, JPanel contenedor) {
        this.cardLayout = cardLayout;
        this.contenedor = contenedor;
        this.jugador = new Jugador();
        jugador.posicionY = SUELO_Y;
        // NPCs
        personajeNPCList.add(new PersonajeNPC(
                304, 450, null,
                new String[]{
                    "¡Hola profesor! Para seguir conversando solo debes presionar la tecla X.",
                    "Muévete con las flechas izquierda y derecha.",
                    "Para saltar, usa la flecha arriba.",
                    "Habla con mi compañero a la derecha usando X.",
                    "Cuidado con los Agobrixianos: la mejor forma de vencerlos es saltando sobre ellos.",
                    "Además, si saltas sobre ellos, saltarás más alto.",
                    "¡Diviértete explorando!"
                }
        ));

        personajeNPCList.add(new PersonajeNPC(
                432, 450, null,
                new String[]{
                    "¿Conoces a Nico Grillo?",
                    "Es un simpático grillo que te ayudará con buenos guiños.",
                    "Dicen que hay uno al principio. Explora a la izquierda.",
                    "Seguro tiene información valiosa para ti.",
                    "Ah, y cuidado: Agobrix, el villano final, preparó un quiz.",
                    "Te pondrá a prueba con preguntas de programación.",
                    "¡No te preocupes! Nico Grillo siempre te ayudará ^_^"
                }
        ));

        personajeNPCList.add(new PersonajeNPC(
                1264, 450, null,
                new String[]{
                    "¡Hey, profesor! ¿Viste que cuando aplastas a un Agobrixiano ganas un sol?",
                    "Usa esas monedas para comprar comida en la pollería más adelante.",
                    "Allí te recibirá un Nico Grillo dependiente con buenos consejos.",
                    "¡No olvides: cada sol vale progreso!"
                }
        ));

        personajeNPCList.add(new PersonajeNPC(
                3120, 450, null,
                new String[]{
                    "Hmm... Nico Grillo está ocupado, pero me dejó pasarte este Guiño Guiño.",
                    "Escucha: ¿Qué es un paradigma?",
                    "Es una filosofía o forma de pensar que evoluciona con el tiempo.",
                    "¡Palabra clave: pensamiento que evoluciona!"
                }
        ));

        personajeNPCList.add(new PersonajeNPC(
                3576, 450, null,
                new String[]{
                    "¡Psst! Nico Grillo me encargó pasarte otro Guiño Guiño mientras resuelve algo.",
                    "Atento: ¿Qué es una pila?",
                    "Es una estructura donde el último en entrar es el primero en salir.",
                    "¡Recuerda: último dentro, primero fuera!"
                }
        ));

        //Nicos Grillos
        NicoGrillo = new PersonajeNPC(
                40, 490, "/sprites/NicoGrilloDerecha.png",
                new String[]{
                    "¡Hola profesor! Soy Nico Grillo, tu fiel ayudante en esta aventura. Guiño, guiño...",
                    "Primero lo primero: ¿sabes qué es una declaración?",
                    "Es cuando reservas un espacio en la memoria y defines el tipo de variable que usarás.",
                    "Un truquito: piensa siempre en 'espacio y tipo'. ¡Así nunca se te olvida!"
                }
        );
        NicoGrillo.setDesplazamientoBocadilloX(+100); //Mueve el bocadillo a la derecha
        personajeNPCList.add(NicoGrillo);

        PersonajeNPC NicoGrillo2 = new PersonajeNPC(
                856, 490, "/sprites/NicoGrillo.png",
                new String[]{
                    "¡Hola de nuevo, profesor! Soy Nico Grillo, tu compañero de secretos. Guiño, guiño...",
                    "Atento: ¿sabes qué es un constructor?",
                    "Es un método especial que crea un objeto y le da forma inicial a sus atributos.",
                    "Recuerda: constructor = crear + inicializar."
                }
        );
        personajeNPCList.add(NicoGrillo2);

        PersonajeNPC NicoGrillo3 = new PersonajeNPC(
                1584, 490, "/sprites/NicoGrillo.png",
                new String[]{
                    "¡Hola de nuevo, profesor! Guiño Guiño...",
                    "Atento: ¿Qué es una lista simple?",
                    "Es una estructura donde cada nodo apunta solo al siguiente.",
                    "¡Recuerda: cada nodo conecta uno tras otro!"
                }
        );
        personajeNPCList.add(NicoGrillo3);

        PersonajeNPC NicoGrillo4 = new PersonajeNPC(
                2088, 490, "/sprites/NicoGrillo.png",
                new String[]{
                    "¡Hola de nuevo, profesor valiente! Guiño Guiño...",
                    "Atento: ¿Qué es una lista doble?",
                    "Es una estructura donde cada nodo apunta al anterior y al siguiente.",
                    "¡Recuerda: ida y vuelta, así funciona la lista doble!"
                }
        );
        personajeNPCList.add(NicoGrillo4);

        PersonajeNPC NicoGrillo5 = new PersonajeNPC(
                2664, 490, "/sprites/NicoGrillo.png",
                new String[]{
                    "¡Hey, profesor intrépido! Guiño Guiño...",
                    "Escucha bien: ¿Qué es un nodo?",
                    "Es una unidad que guarda datos y enlaces a otros nodos.",
                    "¡No olvides: un nodo une datos y caminos!"
                }
        );
        personajeNPCList.add(NicoGrillo5);

        PersonajeNPC NicoGrillo6 = new PersonajeNPC(
                4020, 490, "/sprites/NicoGrillo.png",
                new String[]{
                    "¡Hey aventurero! Perdona por no estar antes...",
                    "Agobrix me jugó una broma y terminé en el hospital... ¡pero ya estoy de vuelta! Guiño Guiño...",
                    "Escucha bien: ¿Qué es una cola?",
                    "Es una estructura donde el primero en entrar es el primero en salir.",
                    "¡Primero dentro, primero fuera! Así funciona una cola. ¡No lo olvides!"
                }
        );
        personajeNPCList.add(NicoGrillo6);

        PersonajeNPC NicoGrillo7 = new PersonajeNPC(
                4504, 490, "/sprites/NicoGrillo.png",
                new String[]{
                    "¡Hola otra vez, viajero curioso! Guiño Guiño...",
                    "Espero que aún tengas espacio para otro secreto de programación.",
                    "¿Qué es un árbol?",
                    "Es una estructura formada por nodos conectados por aristas.",
                    "¡Como un árbol real: ramas y nodos que se extienden y crecen sin parar!",
                    "Oh, por cierto... estás muy cerca del castillo de Agobrix.",
                    "¡No entres todavía! Habla primero con el último Nico Grillo a la derecha del castillo.",
                    "Él tiene el Guiño Guiño final para vencer a Agobrix. ¡Suerte, aventurero!"
                }
        );
        personajeNPCList.add(NicoGrillo7);

        PersonajeNPC NicoGrillo8 = new PersonajeNPC(
                5072, 490, "/sprites/NicoGrillo.png",
                new String[]{
                    "¡Llegaste hasta aquí, valiente profesor! Guiño Guiño...",
                    "Te daré el último secreto antes de enfrentar a Agobrix.",
                    "¿Cuáles son los recorridos de un árbol binario?",
                    "Son tres: PreOrden, InOrden y PostOrden.",
                    "Recuerda bien estos nombres: son la llave para pasar el quiz final.",
                    "Gracias por escucharme en cada paso de tu aventura.",
                    "¡Ahora ve y derrota a Agobrix para salvar a tus estudiantes!",
                    "¡Te deseo la mejor de las suertes, profesor valeroso!"
                }
        );
        NicoGrillo8.setDesplazamientoBocadilloX(-150); //Mueve el bocadillo a la izquierda
        personajeNPCList.add(NicoGrillo8);

        int cantidadEnemigos = 10;
        int rangoMaximoX = 5077;
        int espaciado = rangoMaximoX / (cantidadEnemigos + 1);
        int desplazamientoInicial = 300;

        for (int i = 1; i <= cantidadEnemigos; i++) {
            int posicionX = espaciado * i + desplazamientoInicial;
            double velocidad = 0.8 + Math.random() * 4.5;
            enemigos.add(new EnemigoBasico(posicionX, SUELO_Y + 40, 0.3, velocidad));
        }

        try {
            corazonesTres = ImageIO.read(getClass().getResource("/Sprites/TresCorazones.png"));
            corazonesDos = ImageIO.read(getClass().getResource("/Sprites/DosCorazones.png"));
            corazonesUno = ImageIO.read(getClass().getResource("/Sprites/UnCorazon.png"));
            corazonesVacios = ImageIO.read(getClass().getResource("/Sprites/CorazonesVacios.png"));
            fondo = ImageIO.read(getClass().getResource("/Sprites/fondo.png"));
            iconoInteraccion = ImageIO.read(getClass().getResource("/Sprites/TeclaX.png"));
            iconoMoneda = ImageIO.read(getClass().getResource("/Sprites/Moneda.png"));
            iconoVidas = ImageIO.read(getClass().getResource("/Sprites/Lives.png"));
            iconoCoins = ImageIO.read(getClass().getResource("/Sprites/Coins.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        setFocusable(true);
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                if (volverDesdePolleria) {
                    reiniciarEnemigos();
                    volverDesdePolleria = false;
                }
                reanudarJuego();
                requestFocusInWindow();

                // Mostrar diálogo automáticamente si es la primera vez
                if (!primerNPCMostrado) {
                    for (PersonajeNPC npc : personajeNPCList) {
                        if (Math.abs(jugador.posicionX - npc.posicionX) < 10 && Math.abs(jugador.posicionY - npc.posicionY) < 10) {
                            npc.mostrarDialogo = true;
                            pausarJuego();
                            primerNPCMostrado = true;
                            break; // Solo activa una vez
                        }
                    }
                }
            }

            @Override
            public void componentHidden(java.awt.event.ComponentEvent e) {
                pausarJuego();
            }
        });

        Timer timer = new Timer(60, e -> {
            boolean corriendo = false;

            int LIMITE_IZQUIERDO = 0;
            int LIMITE_DERECHO = 5077;
            if (juegoEnPausa) {
                repaint();
                return;
            }

            if (derechaPresionada && jugador.posicionX + jugador.velocidadMovimiento <= LIMITE_DERECHO) {
                jugador.posicionX += jugador.velocidadMovimiento;
                jugador.mirandoDerecha = false;
                corriendo = true;
            }

            if (izquierdaPresionada && jugador.posicionX - jugador.velocidadMovimiento >= LIMITE_IZQUIERDO) {
                jugador.posicionX -= jugador.velocidadMovimiento;
                jugador.mirandoDerecha = true;
                corriendo = true;
            }

            if (jugador.posicionY < SUELO_Y || jugador.enElAire) {
                velocidadY += gravedad;
                jugador.posicionY += velocidadY;
                jugador.enElAire = true;
                if (jugador.posicionY >= SUELO_Y) {
                    jugador.posicionY = SUELO_Y;
                    velocidadY = 0;
                    jugador.enElAire = false;
                }
            }

            camaraX = jugador.posicionX - 200;
            camaraX = Math.max(0, Math.min(camaraX, fondo.getWidth(null) - getWidth()));
            camaraY = jugador.posicionY - getHeight() / 2 + 32;
            camaraY = Math.max(0, Math.min(camaraY, fondo.getHeight(null) - getHeight()));

            if (Math.abs(jugador.posicionX - NicoGrillo.posicionX) > 50
                    || Math.abs(jugador.posicionY - NicoGrillo.posicionY) > 50) {
                NicoGrillo.mostrarDialogo = false;
            }

            jugador.actualizarImagenMovimiento(corriendo);
            jugador.actualizarEstado();

            Iterator<EnemigoBasico> iterador = enemigos.iterator();
            while (iterador.hasNext()) {
                EnemigoBasico enemigo = iterador.next();

                //Solo se actualiza si está cerca del jugador (600 píxeles de rango)
                if (Math.abs(enemigo.x - jugador.posicionX) < 600) {
                    enemigo.actualizar();
                }

                if (enemigo.estaEliminado()) {
                    iterador.remove();
                    continue;
                }

                if (enemigo.x < -1000 || enemigo.estaAplastado()) {
                    continue;
                }

                Rectangle hitboxJugador = jugador.getHitbox();
                Rectangle hitboxEnemigo = enemigo.getHitbox();
                boolean colision = hitboxJugador.intersects(hitboxEnemigo);

                if (colision && jugador.esInvulnerablePorAji()) {
                    enemigo.aplastarConEfectoAji();

                    jugador.ganarMoneda();
                    reproducirSonido("/sonidos/SonidoMoneda.wav");
                    continue;
                }

                boolean aplastamientoDesdeArriba
                        = hitboxJugador.intersects(enemigo.getHitboxSuperior())
                        && jugador.posicionY + hitboxJugador.height <= enemigo.y + enemigo.getAlturaEscalada() * 0.9;

                if (aplastamientoDesdeArriba) {
                    enemigo.aplastar();
                    velocidadY = -8;
                    jugador.enElAire = true;
                    jugador.ganarMoneda();
                    reproducirSonido("/sonidos/SonidoMoneda.wav");
                } else if (colision) {
                    aplicarDanio();
                }
            }

            repaint();
        });

        timer.start();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_RIGHT ->
                        derechaPresionada = true;
                    case KeyEvent.VK_LEFT ->
                        izquierdaPresionada = true;
                    case KeyEvent.VK_UP -> {
                        if (!jugador.enElAire) {
                            velocidadY = -10;
                            jugador.enElAire = true;
                            reproducirSonido("/sonidos/SonidoSalto.wav");
                        }
                    }

                    case KeyEvent.VK_X -> {
                        interactuarConNPCs();

                        //Entrar a la pollería con margen de 30 píxeles
                        int dxPolleria = Math.abs(jugador.posicionX - 2405);
                        int dyPolleria = Math.abs(jugador.posicionY - 450);
                        if (dxPolleria < 30 && dyPolleria < 30) {
                            cardLayout.show(contenedor, "polleria");
                        }
                        if (dxPolleria < 50 && dyPolleria < 50) {
                            GestorMusica.detener();
                            GestorMusica.reproducir("/sonidos/MusicaPolleria.wav", true);
                            cardLayout.show(contenedor, "polleria");
                        }

                        //Entrar al cuestionario con margen de 30 píxeles
                        int dxPregunta = Math.abs(jugador.posicionX - 4928);
                        int dyPregunta = Math.abs(jugador.posicionY - 450);
                        if (dxPregunta < 30 && dyPregunta < 30) {
                            JFrame ventanaPrincipal = (JFrame) SwingUtilities.getWindowAncestor(PanelDeJuego.this);
                            ventanaPrincipal.setVisible(false);

                            JuegoPreguntas JP = new JuegoPreguntas();
                            JP.setVisible(true);

                            JP.addWindowListener(new java.awt.event.WindowAdapter() {
                                @Override
                                public void windowClosed(java.awt.event.WindowEvent e) {
                                    ventanaPrincipal.setVisible(true);
                                }
                            });
                            return;
                        }

                        // Interacción con NPC del fondo
                        if (e.getKeyCode() == KeyEvent.VK_X) {
                            teclaXPresionada = false;
                        }

                    }
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    derechaPresionada = false;
                }
                if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                    izquierdaPresionada = false;
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(fondo, -camaraX, -camaraY, null);

        final int RANGO_VISIBILIDAD_NPC = 200;

        // Nico Grillo principal
        int dxNPC = Math.abs(jugador.posicionX - NicoGrillo.posicionX);
        int dyNPC = Math.abs(jugador.posicionY - NicoGrillo.posicionY);
        if (dxNPC < RANGO_VISIBILIDAD_NPC && dyNPC < RANGO_VISIBILIDAD_NPC) {
            NicoGrillo.dibujar(g, camaraX, camaraY);

            if (dxNPC < 50 && dyNPC < 50 && !NicoGrillo.mostrarDialogo) {
                g.drawImage(iconoInteraccion,
                        NicoGrillo.posicionX - camaraX + 10,
                        NicoGrillo.posicionY - camaraY - 40,
                        32, 32, null);
            }
        }

        for (PersonajeNPC npc : personajeNPCList) {
            int dx = Math.abs(jugador.posicionX - npc.posicionX);
            int dy = Math.abs(jugador.posicionY - npc.posicionY);

            if (dx < RANGO_VISIBILIDAD_NPC && dy < RANGO_VISIBILIDAD_NPC) {
                npc.dibujar(g, camaraX, camaraY);

                if (dx < 50 && dy < 50 && !npc.mostrarDialogo) {
                    g.drawImage(iconoInteraccion,
                            npc.posicionX - camaraX + 10,
                            npc.posicionY - camaraY - 40,
                            32, 32, null);
                }
            }
        }

        int dxPolleria = Math.abs(jugador.posicionX - POS_POLLERIA.x);
        int dyPolleria = Math.abs(jugador.posicionY - POS_POLLERIA.y);
        if (dxPolleria < 50 && dyPolleria < 50) {
            g.drawImage(iconoInteraccion,
                    POS_POLLERIA.x - camaraX,
                    POS_POLLERIA.y - camaraY - 40,
                    32, 32, null);
        }

        int dxPreguntas = Math.abs(jugador.posicionX - 4928);
        int dyPreguntas = Math.abs(jugador.posicionY - 450);
        if (dxPreguntas < 50 && dyPreguntas < 50) {
            g.drawImage(iconoInteraccion,
                    4928 - camaraX,
                    450 - camaraY - 40,
                    32, 32, null);
        }

        jugador.dibujar(g, camaraX, camaraY);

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
        Image corazones = obtenerSpriteCorazones(jugador.getVidas());
        if (corazones != null) {
            int corazonDrawWidth = 150;
            int corazonDrawHeight = corazonDrawWidth;

            int corazonX = livesX + (livesDrawWidth - corazonDrawWidth) / 2;

            int margenEntre = -40;
            int corazonY = livesY + livesDrawHeight + margenEntre;

            g.drawImage(corazones, corazonX, corazonY, corazonDrawWidth, corazonDrawHeight, null);
        }

        // --- DIBUJO COINS ---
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
        boolean animando = ahora - jugador.getTiempoUltimaMoneda() < DURACION_ANIMACION_MONEDA;
        int tamañoTexto = animando ? 28 : 20;

        g.setFont(new Font("Arial", Font.BOLD, tamañoTexto));
        g.setColor(Color.BLACK);

        // El texto se alinea centrado verticalmente con la moneda
        int textoX = monedaX + monedaDrawWidth + 10;
        int textoY = monedaY + monedaDrawHeight - 5;

        g.drawString("x " + jugador.getMonedas(), textoX, textoY);

        for (EnemigoBasico enemigo : enemigos) {
            enemigo.dibujar(g, camaraX, camaraY);
        }
    }

    public void setVolverDesdePolleria(boolean valor) {
        this.volverDesdePolleria = valor;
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
                corazonesVacios;
        };
    }

    public void reiniciarEnemigos() {
        enemigos.clear();

        int cantidadEnemigos = 10;
        int espacio = 5077 / (cantidadEnemigos + 1);
        int desplazamientoInicial = 300;

        for (int i = 1; i <= cantidadEnemigos; i++) {
            int x = i * espacio;
            if (i == 1) {
                x += desplazamientoInicial;
            }
            double escala = 0.3;
            double velocidad = 0.8 + Math.random() * 4.5;
            enemigos.add(new EnemigoBasico(x, SUELO_Y + 40, escala, velocidad));
        }
    }

    private void interactuarConNPCs() {
        // Nico Grillo
        int dxNPC = Math.abs(jugador.posicionX - NicoGrillo.posicionX);
        int dyNPC = Math.abs(jugador.posicionY - NicoGrillo.posicionY);
        if (dxNPC < 50 && dyNPC < 50) {
            if (!NicoGrillo.mostrarDialogo) {
                NicoGrillo.mostrarDialogo = true;
                pausarJuego();
            } else {
                NicoGrillo.avanzarDialogo();
                if (!NicoGrillo.mostrarDialogo) {
                    reanudarJuego();
                }
            }
            return; // Si interactuó con Nico, no sigue con los demás
        }

        // NPCs del fondo
        for (PersonajeNPC npc : personajeNPCList) {
            int dx = Math.abs(jugador.posicionX - npc.posicionX);
            int dy = Math.abs(jugador.posicionY - npc.posicionY);
            if (dx < 50 && dy < 50) {
                if (!npc.mostrarDialogo) {
                    npc.mostrarDialogo = true;
                    pausarJuego();
                } else {
                    npc.avanzarDialogo();
                    if (!npc.mostrarDialogo) {
                        reanudarJuego();
                    }
                }
                return; // Si interactuó con un NPC, no sigue con los demás
            }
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

    private void aplicarDanio() {
        if (!jugador.esInvulnerable() && jugador.getVidas() > 0) {
            jugador.recibirDanio();
            jugador.activarInvulnerabilidad();

            if (jugador.getVidas() == 0) {
                GestorMusica.detener();
                GestorMusica.reproducir("/sonidos/MusicaDerrota.wav", true);
                cardLayout.show(contenedor, "gameover");
            } else {
                reproducirSonido("/sonidos/DanioJugador.wav");
            }
        }
    }

    public void pausarJuego() {
        juegoEnPausa = true;
    }

    public void reanudarJuego() {
        juegoEnPausa = false;
    }

    public void setContenedor(CardLayout cardLayout, JPanel contenedor) {
        this.cardLayout = cardLayout;
        this.contenedor = contenedor;
    }

}
