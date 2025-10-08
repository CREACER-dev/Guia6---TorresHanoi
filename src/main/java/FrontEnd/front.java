package FrontEnd;

import BackEnd.*;
import PilaEnlazada.Pila;
import common.*;
import java.util.ArrayList;

public class front extends javax.swing.JFrame {

    private Juego TorreHanoi;
    private basePilas BasePilas;
    private PilaFront pilaA;
    private PilaFront pilaB;
    private PilaFront pilaC;
    private ArrayList<Pila> pilas;

    public front() {
        initComponents();
        initMyComponents();
        
    }

    private void initMyComponents() {
        TorreHanoi = new Juego(jPanel1);
        BasePilas = new basePilas();
        pilaA = new PilaFront(TorreHanoi.getColors(), TorreHanoi.getDiscosDeJuego(), TorreHanoi.getPilaA());
        pilaB = new PilaFront(TorreHanoi.getColors(), TorreHanoi.getDiscosDeJuego(), TorreHanoi.getPilaB());
        pilaC = new PilaFront(TorreHanoi.getColors(), TorreHanoi.getDiscosDeJuego(), TorreHanoi.getPilaC());
        jLabelTittle.setText("Movimientos: " + Integer.toString(TorreHanoi.getMovimientos()));
        jLabelFooter.setText("Bienvenido");
        TorreHanoi.resetJLabelFooter(jLabelFooter);
        jPanelBasePilas.add(BasePilas);
        jPanelPilaA.add(pilaA);
        jPanelPilaB.add(pilaB);
        jPanelPilaC.add(pilaC);
    }

    private void repaintComponent() {
        jPanelPilaA.repaint();
        jPanelPilaB.repaint();
        jPanelPilaC.repaint();
    }

    private Pila validarSiHayClicked() {
        pilas = new ArrayList<>();
        pilas.add(TorreHanoi.getPilaA());
        pilas.add(TorreHanoi.getPilaB());
        pilas.add(TorreHanoi.getPilaC());
        for (Pila pilaTemp : pilas) {
            if (pilaTemp.isEmpty()) {
                continue;
            }
            if (((Disco) pilaTemp.peek()).getState() == "mouseClicked") {
                return pilaTemp;
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabelTittle = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanelPilas = new javax.swing.JPanel();
        jPanelPilaA = new javax.swing.JPanel();
        jPanelPilaB = new javax.swing.JPanel();
        jPanelPilaC = new javax.swing.JPanel();
        jPanelBasePilas = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabelFooter = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBounds(new java.awt.Rectangle(0, 34, 400, 300));
        setMinimumSize(new java.awt.Dimension(400, 300));

        jPanel1.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                jPanel1ComponentResized(evt);
            }
        });

        jPanel2.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabelTittle.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabelTittle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTittle.setText("jLabel");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelTittle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelTittle, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
        );

        jPanel3.setBackground(new java.awt.Color(0, 0, 0));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanelPilas.setLayout(new java.awt.GridLayout(1, 0));

        jPanelPilaA.setBackground(new java.awt.Color(51, 51, 255));
        jPanelPilaA.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanelPilaAMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanelPilaAMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanelPilaAMouseExited(evt);
            }
        });
        jPanelPilaA.setLayout(new java.awt.BorderLayout());
        jPanelPilas.add(jPanelPilaA);

        jPanelPilaB.setBackground(new java.awt.Color(255, 51, 51));
        jPanelPilaB.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanelPilaBMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanelPilaBMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanelPilaBMouseExited(evt);
            }
        });
        jPanelPilaB.setLayout(new java.awt.BorderLayout());
        jPanelPilas.add(jPanelPilaB);

        jPanelPilaC.setBackground(new java.awt.Color(102, 255, 102));
        jPanelPilaC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanelPilaCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanelPilaCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanelPilaCMouseExited(evt);
            }
        });
        jPanelPilaC.setLayout(new java.awt.BorderLayout());
        jPanelPilas.add(jPanelPilaC);

        jPanel3.add(jPanelPilas, java.awt.BorderLayout.CENTER);

        jPanelBasePilas.setBackground(new java.awt.Color(204, 255, 255));
        jPanelBasePilas.setPreferredSize(new java.awt.Dimension(474, 50));
        jPanelBasePilas.setLayout(new java.awt.BorderLayout());
        jPanel3.add(jPanelBasePilas, java.awt.BorderLayout.PAGE_END);

        jLabelFooter.setFont(new java.awt.Font("Poppins", 0, 16)); // NOI18N
        jLabelFooter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelFooter.setText("jLabel1");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelFooter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelFooter, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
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

    private void jPanelPilaAMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanelPilaAMouseEntered
        if (!TorreHanoi.getPilaA().isEmpty() && !((Disco) TorreHanoi.getPilaA().peek()).getState().equals("mouseClicked")) {
            TorreHanoi.getPilaA().peek().setState("mouseEntered");
            repaintComponent();
        }
    }//GEN-LAST:event_jPanelPilaAMouseEntered

    private void jPanelPilaAMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanelPilaAMouseExited
        if (!TorreHanoi.getPilaA().isEmpty() && !((Disco) TorreHanoi.getPilaA().peek()).getState().equals("mouseClicked")) {
            TorreHanoi.getPilaA().peek().setState("mouseExited");
            repaintComponent();
        }
    }//GEN-LAST:event_jPanelPilaAMouseExited

    private void jPanelPilaAMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanelPilaAMouseClicked
        Pila pilaTemp = validarSiHayClicked();
        try {
            if (!TorreHanoi.getPilaA().isEmpty()) {
                if (pilaTemp == null) {
                    // Subir disco
                    TorreHanoi.getPilaA().peek().setState("mouseClicked");
                } else if (pilaTemp == TorreHanoi.getPilaA()) {
                    // Bajar disco
                    TorreHanoi.getPilaA().peek().setState("mouseEntered");
                } else {
                    // Mover disco
                    ((Disco) TorreHanoi.getPilaA().peek()).setState("mouseExited");
                    TorreHanoi.mover(pilaTemp, TorreHanoi.getPilaA(), jLabelFooter);
                    ((Disco) TorreHanoi.getPilaA().peek()).setState("mouseEntered");
                }
            } else {
                TorreHanoi.mover(pilaTemp, TorreHanoi.getPilaA(), jLabelFooter);
                ((Disco) TorreHanoi.getPilaA().peek()).setState("mouseEntered");
            }
        } catch (NullPointerException ex) {
            System.out.println(ex);
        }
        jLabelTittle.setText("Movimientos: " + Integer.toString(TorreHanoi.getMovimientos()));
        repaintComponent();
        TorreHanoi.validarVictoria(jLabelFooter);
    }//GEN-LAST:event_jPanelPilaAMouseClicked

    private void jPanelPilaBMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanelPilaBMouseEntered
        if (!TorreHanoi.getPilaB().isEmpty() && !((Disco) TorreHanoi.getPilaB().peek()).getState().equals("mouseClicked")) {
            TorreHanoi.getPilaB().peek().setState("mouseEntered");
            repaintComponent();
        }
    }//GEN-LAST:event_jPanelPilaBMouseEntered

    private void jPanelPilaBMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanelPilaBMouseExited
        if (!TorreHanoi.getPilaB().isEmpty() && !((Disco) TorreHanoi.getPilaB().peek()).getState().equals("mouseClicked")) {
            TorreHanoi.getPilaB().peek().setState("mouseExited");
            repaintComponent();
        }
    }//GEN-LAST:event_jPanelPilaBMouseExited

    private void jPanelPilaBMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanelPilaBMouseClicked
        Pila pilaTemp = validarSiHayClicked();
        try {
            if (!TorreHanoi.getPilaB().isEmpty()) {
                if (pilaTemp == null) {
                    // Subir disco
                    TorreHanoi.getPilaB().peek().setState("mouseClicked");
                } else if (pilaTemp == TorreHanoi.getPilaB()) {
                    // Bajar disco
                    TorreHanoi.getPilaB().peek().setState("mouseEntered");
                } else {
                    // Mover disco
                    ((Disco) TorreHanoi.getPilaB().peek()).setState("mouseExited");
                    TorreHanoi.mover(pilaTemp, TorreHanoi.getPilaB(), jLabelFooter);
                    ((Disco) TorreHanoi.getPilaB().peek()).setState("mouseEntered");
                }
            } else {
                TorreHanoi.mover(pilaTemp, TorreHanoi.getPilaB(), jLabelFooter);
                ((Disco) TorreHanoi.getPilaB().peek()).setState("mouseEntered");
            }
        } catch (NullPointerException ex) {
            System.out.println(ex);
        }
        jLabelTittle.setText("Movimientos: " + Integer.toString(TorreHanoi.getMovimientos()));
        repaintComponent();
        TorreHanoi.validarVictoria(jLabelFooter);
    }//GEN-LAST:event_jPanelPilaBMouseClicked

    private void jPanelPilaCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanelPilaCMouseEntered
        if (!TorreHanoi.getPilaC().isEmpty() && !((Disco) TorreHanoi.getPilaC().peek()).getState().equals("mouseClicked")) {
            TorreHanoi.getPilaC().peek().setState("mouseEntered");
            repaintComponent();
        }
    }//GEN-LAST:event_jPanelPilaCMouseEntered

    private void jPanelPilaCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanelPilaCMouseExited
        if (!TorreHanoi.getPilaC().isEmpty() && !((Disco) TorreHanoi.getPilaC().peek()).getState().equals("mouseClicked")) {
            TorreHanoi.getPilaC().peek().setState("mouseExited");
            repaintComponent();
        }
    }//GEN-LAST:event_jPanelPilaCMouseExited

    private void jPanelPilaCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanelPilaCMouseClicked
        Pila pilaTemp = validarSiHayClicked();
        try {
            if (!TorreHanoi.getPilaC().isEmpty()) {
                if (pilaTemp == null) {
                    // Subir disco
                    TorreHanoi.getPilaC().peek().setState("mouseClicked");
                } else if (pilaTemp == TorreHanoi.getPilaC()) {
                    // Bajar disco
                    TorreHanoi.getPilaC().peek().setState("mouseEntered");
                } else {
                    // Mover disco
                    ((Disco) TorreHanoi.getPilaC().peek()).setState("mouseExited");
                    TorreHanoi.mover(pilaTemp, TorreHanoi.getPilaC(), jLabelFooter);
                    ((Disco) TorreHanoi.getPilaC().peek()).setState("mouseEntered");
                }
            } else {
                TorreHanoi.mover(pilaTemp, TorreHanoi.getPilaC(), jLabelFooter);
                ((Disco) TorreHanoi.getPilaC().peek()).setState("mouseEntered");
            }
        } catch (NullPointerException ex) {
            System.out.println(ex);
        }
        jLabelTittle.setText("Movimientos: " + Integer.toString(TorreHanoi.getMovimientos()));
        repaintComponent();
        TorreHanoi.validarVictoria(jLabelFooter);
    }//GEN-LAST:event_jPanelPilaCMouseClicked

    private void jPanel1ComponentResized(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jPanel1ComponentResized
        size.setWidth(jPanelPilaA.getWidth());
        size.setHeight(jPanelPilaA.getHeight());
    }//GEN-LAST:event_jPanel1ComponentResized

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
            java.util.logging.Logger.getLogger(front.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(front.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(front.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(front.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new front().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabelFooter;
    private javax.swing.JLabel jLabelTittle;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanelBasePilas;
    private javax.swing.JPanel jPanelPilaA;
    private javax.swing.JPanel jPanelPilaB;
    private javax.swing.JPanel jPanelPilaC;
    private javax.swing.JPanel jPanelPilas;
    // End of variables declaration//GEN-END:variables
}
