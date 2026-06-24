package labirints;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Stack;
import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;

public class Labirints extends javax.swing.JFrame {
    int m,n; //labirinta rindu un kolonnu skaits
    ArrayList[] labirints;
    Queue<Integer> rinda = new LinkedList<>();
    
    public Labirints() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lasa = new javax.swing.JButton();
        zime = new javax.swing.JButton();
        panelis = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lasa.setText("Uzzīmēt labirintu");
        lasa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lasaActionPerformed(evt);
            }
        });

        zime.setText("Uzzīmēt ceļu");
        zime.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                zimeActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelisLayout = new javax.swing.GroupLayout(panelis);
        panelis.setLayout(panelisLayout);
        panelisLayout.setHorizontalGroup(
            panelisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 625, Short.MAX_VALUE)
        );
        panelisLayout.setVerticalGroup(
            panelisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 267, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(776, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lasa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(zime, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(panelis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lasa)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(zime)
                .addGap(18, 18, 18)
                .addComponent(panelis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lasaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lasaActionPerformed
        try { 
            BufferedReader bufRdr  = new BufferedReader(new FileReader("labirints.txt")); 
            String failaRinda = bufRdr.readLine(); //nolasa no faila vienu teksta rindu
            String[] tmp=failaRinda.split(" ");    //sadala to atsevišķos gabaliņos, kurus saliek masīvā tmp
            m=Integer.parseInt(tmp[0]);            //iegūst rindu skaitu
            n=Integer.parseInt(tmp[1]);            //iegūst kolonnu skaitu
            System.out.println(m+" "+n);           //izvada rindu un kolonnu skaitu testa nolūkiem
            Graphics2D g=(Graphics2D)panelis.getGraphics();
            g.setStroke(new BasicStroke(5));
// jāraksta cikls, kas uzzīmēs m reiz n labirinta rūtiņas
            for(int i=0;i<=m;i++){
                g.drawLine(10, 10+50*i, 10+n*50, 10+50*i);
            }
            for(int i=0;i<=n;i++){
                g.drawLine(10+50*i, 10, 10+50*i, 10+m*50);
            }
            
            //Labirinta dati
            labirints = new ArrayList[m*n];
            for(int i=0; i<labirints.length; i++){
                failaRinda = bufRdr.readLine();
                tmp=failaRinda.split(" ");
                labirints[i]=new ArrayList<Integer>();
                for(int j=1;j<tmp.length;j++){
                    labirints[i].add(Integer.parseInt(tmp[j]));
                }
            }
            
            g.setColor(panelis.getBackground());
            g.setStroke(new BasicStroke(5));
// te jāraksta cikls, kas lasa katru no m reiz n faila rindām un izmanto datus, 
// lai dzēstu sienas starp kaimiņu rūtiņām. Dzēšana notiek, pārvelkot līniju fona krāsā
            
            int nobide = 5;
            for(int i=0; i<labirints.length; i++){
                int r0 = Math.floorDiv(i, n);
                int k0 = Math.floorMod(i, n);
                
                for(int j=0; j<labirints[i].size(); j++){
                    int index = Integer.valueOf(labirints[i].get(j).toString())-1;
                    int r1 = Math.floorDiv(index, n);
                    int k1 = Math.floorMod(index, n);
                    
                    if(r0==r1){
                        if(k0>k1)g.drawLine((k1+1)*50+10, 10+50*r1+nobide, (k1+1)*50+10, 10+50*(r1+1)-nobide);
                        else if(k1>k0)g.drawLine((k0+1)*50+10, 10+50*r1+nobide, (k0+1)*50+10, 10+50*(r1+1)-nobide);
                        else System.out.println("Kļūda dzēšanā!");
                    }
                    else if(k0==k1){
                        if(r0>r1)g.drawLine(10+50*k1+nobide, (r1+1)*50+10, 10+50*(k1+1)-nobide, (r1+1)*50+10);
                        else if(r1>r0)g.drawLine(10+50*k1+nobide, (r0+1)*50+10, 10+50*(k1+1)-nobide, (r0+1)*50+10);
                        else System.out.println("Kļūda dzēšanā!");
                    }
                    else{
                        System.out.println("Kļūda dzēšanā!");
                    }
                }
            }
        } catch (IOException e) { 
            System.err.println(e); 
            System.exit(1); 
    } 
        
    }//GEN-LAST:event_lasaActionPerformed

    private void zimeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_zimeActionPerformed
      // te jānolasa lietotāja vēlmes no kuras uz kuru rūtiņu jāmeklē ceļš
        zimetCelu(1,6);
    }//GEN-LAST:event_zimeActionPerformed
    
    public void bfs(int vs, int ve){
        rinda = new LinkedList<>();
        ArrayList[] apmeklets = new ArrayList();
        rinda.add(vs);
        
    }
    
    public void zimetCelu(int no,int uz){
       Stack<Integer> cels=mekletCelu(no,uz);
       Graphics g=panelis.getGraphics();
       // te jāraksta cikls ceļa zimēšanai
       g.setColor(Color.red);
       g.drawLine(10,10, 10, 30);
    }
    public Stack<Integer> mekletCelu(int no, int uz){
        Stack<Integer> cels=new Stack();
        // te jāraksta ceļa meklēšnas algoritms
        return cels;
    }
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
            java.util.logging.Logger.getLogger(Labirints.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Labirints.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Labirints.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Labirints.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Labirints().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton lasa;
    private javax.swing.JPanel panelis;
    private javax.swing.JButton zime;
    // End of variables declaration//GEN-END:variables
}
