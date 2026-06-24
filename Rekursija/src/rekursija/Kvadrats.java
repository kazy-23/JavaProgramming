package rekursija;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import javax.swing.JPanel;

public class Kvadrats extends javax.swing.JFrame {

    public Kvadrats() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        poga2 = new javax.swing.JButton();
        poga1 = new javax.swing.JButton();
        clear = new javax.swing.JButton();
        triangle = new javax.swing.JButton();
        parsla = new javax.swing.JButton();
        koks = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        poga2.setText("Paklājs");
        poga2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                poga2ActionPerformed(evt);
            }
        });
        jPanel1.add(poga2, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 40, -1, -1));

        poga1.setText("Kubs");
        poga1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                poga1ActionPerformed(evt);
            }
        });
        jPanel1.add(poga1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 10, -1, -1));

        clear.setText("Clear");
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        jPanel1.add(clear, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 270, -1, -1));

        triangle.setText("Trijsturis");
        triangle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                triangleActionPerformed(evt);
            }
        });
        jPanel1.add(triangle, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 70, -1, -1));

        parsla.setText("Pārsla");
        parsla.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                parslaActionPerformed(evt);
            }
        });
        jPanel1.add(parsla, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 100, -1, -1));

        koks.setText("Koks");
        koks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                koksActionPerformed(evt);
            }
        });
        jPanel1.add(koks, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 130, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void poga2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_poga2ActionPerformed
        Graphics g = jPanel1.getGraphics();
        g.setColor(Color.green);
        g.fillRect(200 - 75, 150 - 75, 150, 150);
        serpPakl(200, 150, 150);
    }//GEN-LAST:event_poga2ActionPerformed

    private void poga1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_poga1ActionPerformed
        kvadratsDraw(200, 150, 100);
    }//GEN-LAST:event_poga1ActionPerformed

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        Graphics g = jPanel1.getGraphics();
        g.clearRect(0, 0, 320, 300);
    }//GEN-LAST:event_clearActionPerformed

    private void triangleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_triangleActionPerformed
        serpTrij(200, 150, 100);
    }//GEN-LAST:event_triangleActionPerformed

    private void parslaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_parslaActionPerformed
        parslaDraw(175, 150, 75, 5);
    }//GEN-LAST:event_parslaActionPerformed

    private void koksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_koksActionPerformed
        Graphics2D g = (Graphics2D)jPanel1.getGraphics();
        g.setStroke(new BasicStroke((float)(5)));
        g.drawLine(170, 270, 170, 200);
        koksDraw(170, 200, 45, Math.PI/2);
    }//GEN-LAST:event_koksActionPerformed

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
            java.util.logging.Logger.getLogger(Kvadrats.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Kvadrats.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Kvadrats.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Kvadrats.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Kvadrats().setVisible(true);
            }
        });

    }

    void koksDraw(double x, double y, double h, double alfa) {
        if (h < 8) {
            return;
        }
        Graphics2D g = (Graphics2D)jPanel1.getGraphics();
        g.setStroke(new BasicStroke((float)(h/10)));
        g.drawLine((int)x,(int)y,(int) (x + h * Math.cos(alfa - Math.PI/6)), (int) (y - h * Math.sin(alfa - Math.PI/6)));
        koksDraw((int) (x + h * Math.cos(alfa - Math.PI/6)), (int) (y - h * Math.sin(alfa - Math.PI/6)), h*.8, alfa - Math.PI/6);
        g.drawLine((int)x,(int)y,(int) (x + h * Math.cos(alfa + Math.PI/6)), (int) (y - h * Math.sin(alfa + Math.PI/6)));
        koksDraw((int) (x + h * Math.cos(alfa + Math.PI/6)), (int) (y - h * Math.sin(alfa + Math.PI/6)), h*.8, alfa + Math.PI/6);
    }

    void parslaDraw(double x, double y, double r, double n) {
        if (r < 1) {
            return;
        }
        Graphics g = jPanel1.getGraphics();
        g.setColor(Color.BLUE);
        if (r < 5) {
            g.setColor(Color.CYAN);
        }
        double al = Math.PI / n * 2;
        for (int i = 0; i < n; i++) {
            g.drawLine((int) (x + r * Math.cos(al * i)), (int) (y - r * Math.sin(al * i)), (int) x, (int) y);
            parslaDraw((int) (x + r * Math.cos(al * i)), (int) (y - r * Math.sin(al * i)), r / 3, n);
        }
    }

    void kvadratsDraw(int x, int y, int a) {
        if (a < 1) {
            return;
        }
        Graphics g = jPanel1.getGraphics();
        g.setColor(Color.green);
        g.fillRect(x - a / 2, y - a / 2, a, a);
        kvadratsDraw(x, y - a / 3 * 2, a / 3);
        kvadratsDraw(x - a / 3 * 2, y, a / 3);
        kvadratsDraw(x, y + a / 3 * 2, a / 3);
        kvadratsDraw(x + a / 3 * 2, y, a / 3);
    }

    void serpPakl(int x, int y, int a) {
        if (a < 5) {
            return;
        }
        Graphics g = jPanel1.getGraphics();
        g.clearRect(x - a / 6, y - a / 6, a / 3, a / 3);
        serpPakl(x - a / 2 + a / 6, y - a / 2 + a / 6, a / 3);
        serpPakl(x - a / 2 + a / 6, y + a / 2 - a / 6, a / 3);
        serpPakl(x + a / 2 - a / 6, y - a / 2 + a / 6, a / 3);
        serpPakl(x + a / 2 - a / 6, y + a / 2 - a / 6, a / 3);
        serpPakl(x, y - a / 2 + a / 6, a / 3);
        serpPakl(x, y + a / 2 - a / 6, a / 3);
        serpPakl(x + a / 2 - a / 6, y, a / 3);
        serpPakl(x - a / 2 + a / 6, y, a / 3);

    }

    void serpTrij(double x, double y, double r) {
        if (r < 5) {
            return;
        }
        Graphics g = jPanel1.getGraphics();
        nsturis(x, y, r, 3);
        double al = Math.PI / 3 * 2;
        for (int i = 0; i < 3; i++) {
            serpTrij(x + r / 2 * Math.cos(al * i), y - r / 2 * Math.sin(al * i), r / 2);
        }
    }

    void nsturis(double xc, double yc, double r, int n) {
        Graphics g = jPanel1.getGraphics();
        double al = Math.PI / n * 2;
        for (int i = 0; i < n; i++) {
            g.drawLine((int) (xc + r * Math.cos(al * i)), (int) (yc - r * Math.sin(al * i)),
                    (int) (xc + r * Math.cos(al * (i + 1))), (int) (yc - r * Math.sin(al * (i + 1))));
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton clear;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton koks;
    private javax.swing.JButton parsla;
    private javax.swing.JButton poga1;
    private javax.swing.JButton poga2;
    private javax.swing.JButton triangle;
    // End of variables declaration//GEN-END:variables
}
