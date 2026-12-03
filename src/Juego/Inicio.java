package Juego;

import java.awt.CardLayout;
import javax.swing.JPanel;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class Inicio extends javax.swing.JFrame {

    private CardLayout cardLayout;
    private JPanel contenedor;
    private PanelDeJuego panelJuego;
    private PanelPolleria panelPolleria;
    private PantallaGameOver pantallaGameOver;

    public Inicio() {
        initComponents();

        setTitle("UTEPINOS RESCUE - MENÚ");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        GestorMusica.reproducir("/sonidos/MusicaInicio.wav", true);

        cardLayout = new CardLayout();
        contenedor = new JPanel(cardLayout);

        panelJuego = new PanelDeJuego(cardLayout, contenedor);

        panelPolleria = new PanelPolleria(cardLayout, contenedor, panelJuego);

        pantallaGameOver = new PantallaGameOver(cardLayout, contenedor, this);

        contenedor.add(panelJuego, "juego");
        contenedor.add(panelPolleria, "polleria");
        contenedor.add(pantallaGameOver, "gameover");
        contenedor.add(this.getContentPane(), "inicio");

        setContentPane(contenedor);
        cardLayout.show(contenedor, "inicio");
    }

    public void reiniciarJuegoDesdeCero() {
        // 1. Crear nuevo juego
        panelJuego = new PanelDeJuego(cardLayout, contenedor);

        // 2. Crear nueva pollería que esté enlazada con el nuevo juego
        panelPolleria = new PanelPolleria(cardLayout, contenedor, panelJuego);

        // 3. Reagregar ambos paneles al contenedor (sobrescriben si ya existen)
        contenedor.add(panelJuego, "juego");
        contenedor.add(panelPolleria, "polleria");

        // 4. Reiniciar música
        GestorMusica.detener();
        GestorMusica.reproducir("/sonidos/MusicaFondo.wav", true);

        // 5. Mostrar panel de juego
        cardLayout.show(contenedor, "juego");
        panelJuego.requestFocusInWindow();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPlfondo = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPlfondo.setBackground(new java.awt.Color(0, 0, 0));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagen/BotonPlay.png"))); // NOI18N
        jButton1.setPreferredSize(new java.awt.Dimension(121, 46));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagen/FondoInicio.png"))); // NOI18N

        javax.swing.GroupLayout jPlfondoLayout = new javax.swing.GroupLayout(jPlfondo);
        jPlfondo.setLayout(jPlfondoLayout);
        jPlfondoLayout.setHorizontalGroup(
            jPlfondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPlfondoLayout.createSequentialGroup()
                .addGap(328, 328, 328)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPlfondoLayout.setVerticalGroup(
            jPlfondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPlfondoLayout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(49, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPlfondo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPlfondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        ConversacionFrame cf = new ConversacionFrame(cardLayout, contenedor, panelJuego);
        cf.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Inicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Inicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Inicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Inicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                Inicio inicio = new Inicio();
                inicio.setVisible(true);
                Fps.iniciar(inicio);

            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPlfondo;
    // End of variables declaration//GEN-END:variables
}
