package Juego;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.JOptionPane;
import javax.swing.Timer;

public class JuegoPreguntas extends javax.swing.JFrame {

    static String textoBaseDePreguntas
            = "¿Qué es una declaración?\tEs reservar espacio y definir su tipo en memoria\tEs declarar tus impuestos a SUNAT\tEs instruir al compilador a ejecutar algo\tEs ser sincero con tus sentimientos con otra persona"
            + "\n"
            + "¿Qué es un constructor?\tEs para crear objetos e inicializar atributos\tEs el que construyó mi casa\tEs un método que devuelve un valor calculado\tEs una estructura que inicializa recursos externos"
            + "\n"
            + "¿Qué es una lista Simple?\tEs una estructura donde cada nodo apunta solo al siguiente\tEs una estructura lineal pero con enlaces múltiples en cada nodo\tEs una colección de elementos ordenados jerárquicamente\tEs una lista de compras con pocas cosas"
            + "\n"
            + "¿Qué es una lista Doble?\tEs cuando cada nodo contiene dos enlaces, uno al nodo anterior y otro al siguiente\tEs una lista que permite insertar elementos en posiciones aleatorias\tEs una estructura que limita el acceso por índices fijos\tEs un grafo dirigido con enlaces múltiples"
            + "\n"
            + "¿Qué es un Nodo?\tEs una estructura que contiene datos y enlaces a otros nodos\tEs un contenedor que solo almacena claves únicas sin enlaces\tEs un nudo en una cuerda\tEs un punto de acceso fijo en un archivo de texto plano"
            + "\n"
            + "¿Qué es un Paradigma?\tEs una filosofía, una forma de pensar que va evolucionando constantemente\tEs un modelo de programación con reglas estrictas únicas\tEs un estilo rígido que no permite cambios\tEs una técnica de compilación sin dependencias externas"
            + "\n"
            + "¿Qué es una pila?\tEs una estructura de datos que funciona como (El último que entra es el primero en salir)\tEs una estructura de datos que funciona como (El primero que entra es el primero en salir)\tEs una cola prioritaria que atiende valores mínimos primero\tEs un almacén de energía"
            + "\n"
            + "¿Qué es una cola?\tEs una estructura de datos que funciona como (El primero que entra es el primero en salir)\tEs una estructura de datos que funciona como (El último que entra es el primero en salir)\tEs una pila que invierte el orden de extracción\tEs lo que tiene un animal atrás"
            + "\n"
            + "¿Qué es un árbol?\tEs un conjunto de nodos y aristas\tEs una estructura acíclica con enlaces cruzados aleatorios\tEs una planta que ayuda al planeta\tEs una colección no ordenada de pares clave-valor"
            + "\n"
            + "¿Cuáles son los recorridos de árboles binarios?\tPreOrden-InOrden-PostOrden\tIzquierda-Derecha-Raíz\tAleatorio-Cíclico-Lineal\tSubida-Bajada-Repetición";

    static String[] renglones = textoBaseDePreguntas.split("\n");
    static int cantidadDePreguntas = renglones.length;
    static String[][] baseDePreguntas = new String[cantidadDePreguntas][5];

    String[] preguntaEscogida;
    String pregunta;
    String respuesta;
    //
    private Timer timer;
    int vidaJugador = 1000;
    int vidaEnemigo = 1000;
    int tiempoRestante = 30;

    //
    ArrayList<String> Opciones = new ArrayList<>();

    int n_pregunta = 0;

    //temporizador 
    private void iniciarTemporizador() {
        timer = new javax.swing.Timer(1000, new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                tiempoRestante--;
                lblTimer.setText("Tiempo: " + tiempoRestante);
                if (tiempoRestante <= 0) {
                    timer.stop();
                    vidaJugador -= 100;
                    actualizarVidas();
                    JOptionPane.showMessageDialog(null, "¡Se acabó el tiempo!");
                    revisarFinDelJuego();
                    // Solo continuar si aún no terminó el juego
                    if (vidaJugador > 0 && vidaEnemigo > 0 && n_pregunta < cantidadDePreguntas) {
                        jugar();
                    }
                }
            }
        });
        timer.start();
    }

    private void actualizarVidas() {
        lblVidaJugador.setText("Vida Jugador: " + vidaJugador);
        lblVidaEnemigo.setText("Vida Enemigo: " + vidaEnemigo);
    }

    private void revisarFinDelJuego() {
        if (vidaJugador <= 0) {
            timer.stop();
            Derrota defeat = new Derrota();
            defeat.setVisible(true);
            this.setVisible(false);
            reiniciarJuego();
        } else if (vidaEnemigo <= 0) {
            timer.stop();
            Victory win = new Victory();
            win.setVisible(true);
            this.setVisible(false);
            reiniciarJuego();
        } else if (n_pregunta >= cantidadDePreguntas) {
            // Fin por agotarse las preguntas
            timer.stop();

            if (vidaJugador > vidaEnemigo) {
                Victory win = new Victory();
                win.setVisible(true);
                this.setVisible(false);
            } else if (vidaJugador < vidaEnemigo) {
                Derrota defeat = new Derrota();
                defeat.setVisible(true);
                this.setVisible(false);
            } else {
                Derrota defeat = new Derrota();
                defeat.setVisible(true);
                this.setVisible(false);
                reiniciarJuego();
            }
        }
    }

    private void reiniciarJuego() {
        vidaJugador = 1000;
        vidaEnemigo = 1000;
        n_pregunta = 0;
        actualizarVidas();
        jugar();
    }

//pregunta aleatoria
    public void escogerPregunta(int n) {
        preguntaEscogida = baseDePreguntas[n];
        pregunta = preguntaEscogida[0];
        respuesta = preguntaEscogida[1];
        Opciones.clear();
        for (int i = 1; i < preguntaEscogida.length; i++) {
            Opciones.add(preguntaEscogida[i]);
        }
        for (int i = 0; i < 4; i++) {
            Collections.shuffle(Opciones);
        }
    }

//
    public void mostrarPregunta() {
        jLabel1.setText(pregunta);
        jButton1.setText(Opciones.get(0));
        jButton2.setText(Opciones.get(1));
        jButton3.setText(Opciones.get(2));
        jButton4.setText(Opciones.get(3));
    }

    void escogerRespuesta(int n) {
        timer.stop();
        if (Opciones.get(n).equals(respuesta)) {
            vidaEnemigo -= 100;
        } else {
            vidaJugador -= 100;

        }
        actualizarVidas();
        revisarFinDelJuego();
        if (vidaJugador > 0 && vidaEnemigo > 0 && n_pregunta < cantidadDePreguntas) {
            jugar();
        }
    }

    public void jugar() {
        if (n_pregunta >= cantidadDePreguntas) {
            // Ya no hay más preguntas: fin del juego
            revisarFinDelJuego();
            return;
        }

        //
        tiempoRestante = 30;
        lblTimer.setText("Tiempo: " + tiempoRestante);
        if (timer != null) {
            timer.restart();
        }

        escogerPregunta(n_pregunta);
        mostrarPregunta();
        n_pregunta++;
    }

    public JuegoPreguntas() {
        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                GestorMusica.detener();
                GestorMusica.reproducir("/sonidos/BatallaFinal.wav", true);
            }
        });
        for (int i = 0; i < renglones.length; i++) {
            String renglon = renglones[i];
            baseDePreguntas[i] = renglon.split("\t");
        }
        initComponents();
        setTitle("UTEPINOS RESCUE - BATALLA FINAL");
        setSize(800, 700);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        jugar();
        //
        iniciarTemporizador();
        lblVidaJugador.setText("Vida Jugador: 1000");
        lblVidaEnemigo.setText("Vida Enemigo: 1000");
        lblTimer.setText("Tiempo: 30");

        jButton1.setFocusPainted(false);
        jButton2.setFocusPainted(false);
        jButton3.setFocusPainted(false);
        jButton4.setFocusPainted(false);

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLblFondo = new javax.swing.JLabel();
        lblTimer = new javax.swing.JLabel();
        lblVidaJugador = new javax.swing.JLabel();
        lblVidaEnemigo = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        jButton1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        jButton1.setText("jButton1");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagen/pelea.png"))); // NOI18N

        lblTimer.setFont(new java.awt.Font("Segoe UI Variable", 3, 14)); // NOI18N
        lblTimer.setForeground(new java.awt.Color(255, 255, 255));

        lblVidaJugador.setFont(new java.awt.Font("Segoe UI Variable", 3, 14)); // NOI18N
        lblVidaJugador.setForeground(new java.awt.Color(255, 255, 255));

        lblVidaEnemigo.setFont(new java.awt.Font("Segoe UI Variable", 3, 14)); // NOI18N
        lblVidaEnemigo.setForeground(new java.awt.Color(255, 255, 255));

        jButton2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        jButton2.setText("jButton2");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        jButton3.setText("jButton3");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        jButton4.setText("jButton4");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLblFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(lblVidaJugador, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblTimer, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(45, 45, 45)
                        .addComponent(lblVidaEnemigo, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(68, 68, 68))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jButton4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLblFondo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblVidaEnemigo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblVidaJugador, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTimer, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton4)
                .addContainerGap(62, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        escogerRespuesta(0);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        escogerRespuesta(1);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        escogerRespuesta(2);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        escogerRespuesta(3);
    }//GEN-LAST:event_jButton4ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JuegoPreguntas().setVisible(true);
            }
        });

    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLblFondo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblTimer;
    private javax.swing.JLabel lblVidaEnemigo;
    private javax.swing.JLabel lblVidaJugador;
    // End of variables declaration//GEN-END:variables
}
