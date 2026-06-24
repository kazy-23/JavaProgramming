import java.awt.Graphics;
import java.io.File;
import java.util.Random;
import javax.swing.JOptionPane;
import java.util.Scanner;

public class karat extends javax.swing.JFrame {

    String word;
    int mistakes = 0;
    boolean sakts = false;
    boolean fileLoaded = false;
    String[] vardi = new String[20];
    
    public karat() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new javax.swing.JPanel();
        zimet = new javax.swing.JButton();
        vards = new javax.swing.JLabel();
        minet = new javax.swing.JButton();
        input = new javax.swing.JTextField();
        sakt = new javax.swing.JButton();
        burti = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 270, Short.MAX_VALUE)
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 216, Short.MAX_VALUE)
        );

        zimet.setText("Zīmēt");
        zimet.setEnabled(false);
        zimet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                zimetActionPerformed(evt);
            }
        });

        vards.setFont(new java.awt.Font("Tahoma", 0, 48)); // NOI18N
        vards.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        vards.setText("----------");

        minet.setText("Minēt");
        minet.setEnabled(false);
        minet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                minetActionPerformed(evt);
            }
        });

        input.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inputActionPerformed(evt);
            }
        });

        sakt.setText("Sākt");
        sakt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saktActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(vards, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(zimet, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 281, Short.MAX_VALUE)
                    .addComponent(sakt, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(input)
                    .addComponent(minet, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(burti, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(sakt, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(zimet, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(burti, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(vards, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                        .addComponent(input, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(minet, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void zimetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_zimetActionPerformed
        DrawAll();
    }//GEN-LAST:event_zimetActionPerformed

    private void minetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_minetActionPerformed
        String burts = input.getText();
        if(burts.length()==0 || burts.length()>1){
            JOptionPane.showMessageDialog(this, "Ievadi vienu burtu!");
            input.setText("");
            return;
        }
        if(CheckRepetition(burts)){
            JOptionPane.showMessageDialog(this, "Tu jau mēģināji šo burtu!");
            input.setText("");
            return;
        }
        burti.setText(burti.getText() + burts + ",");
        CheckLetter(burts);
        //pārbaudīt, vai nav skaitlis
        input.setText("");
    }//GEN-LAST:event_minetActionPerformed

    private void saktActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saktActionPerformed
        word = GetRandomName();
        vards.setText("");
        String out = "";
        for(int i = 0; i<word.length(); i++){
            out += "-";
        }
        vards.setText(out);
        Graphics g = panel.getGraphics();
        g.clearRect(0, 0, 500, 500);
        sakt.setEnabled(false);
        minet.setEnabled(true);
        sakts = true;
    }//GEN-LAST:event_saktActionPerformed

    private void inputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inputActionPerformed
        if(!sakts){
            input.setText("");
            return;
        }
        
        String burts = input.getText();
        if(burts.length() == 1){
            minet.setEnabled(true);
        }
        else{
            minet.setEnabled(false);
        }
    }//GEN-LAST:event_inputActionPerformed

    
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
            java.util.logging.Logger.getLogger(karat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(karat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(karat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(karat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new karat().setVisible(true);
                
            }
        });
    }
    
    public void Draw(int k){
        Graphics g = panel.getGraphics();
        
        if(k == 0) g.drawLine(25, 215, 75, 215);
        if(k == 1) g.drawLine(50, 250, 50, 50);
        if(k == 2) g.drawLine(50, 50, 150, 50);
        if(k == 3) g.drawLine(150, 50, 150, 75);
        if(k == 4) g.drawOval(135, 75, 30, 30);
        if(k == 5) g.drawLine(150, 105, 150, 150);
        if(k == 6) g.drawLine(150, 150, 135, 190);
        if(k == 7) g.drawLine(150, 150, 165, 190);
        if(k == 8) g.drawLine(150, 105, 135, 150);
        if(k == 9) g.drawLine(150, 105, 165, 150);

    }
    
    // Lai izmantotu vajag ieslēgt ZĪMĒT pogu
    public void DrawAll(){
        for(int i=0;i<10;i++){
            Draw(i);
        }
    }
    
    String GetRandomName(){
        if(!fileLoaded){
            System.out.println("Loading file...");
            try{
                Scanner sc = new Scanner(new File("vardi.txt"));
                String s = sc.nextLine();
                vardi = s.split(" ");
                Random rd = new Random();
                fileLoaded = true;
                return vardi[rd.nextInt(20)];
            }
            catch(Exception ex){
                JOptionPane.showMessageDialog(this, "Netika atrasts fails!");
                minet.setEnabled(false);
            }
        }
        System.out.println("File loaded!");
        Random rd = new Random();
        return vardi[rd.nextInt(20)];
    }
    
    void CheckLetter(String burts){
        String prev = vards.getText();
        String rez = "";
        boolean isIn = false;
        for(int i = 0; i<word.length(); i++){
            if(burts.equals(word.substring(i, i+1))){
                rez += burts;
                isIn = true;
            }
            else{
                rez += prev.substring(i, i+1);
            }
        }
        
        if(!isIn){
            Draw(mistakes);
            mistakes++;
        }
        
        if(mistakes >= 10){
            System.out.println("No...");
            JOptionPane.showMessageDialog(this, "Tu zaudēji... Vārds bija " + word);
            ResetGame();
        }
        
        vards.setText(rez);
        if(rez.equals(word)){
            System.out.println("YES!!");
            JOptionPane.showMessageDialog(this, "Tu uzminēji vārdu!");
            ResetGame();
        }
    }
    
    void ResetGame(){
        Graphics g = panel.getGraphics();
        g.clearRect(0, 0, 250, 250);
        vards.setText("----");
        sakt.setEnabled(true);
        minet.setEnabled(false);
        mistakes = 0;
        word = "";
        burti.setText("");
        sakts = false;
    }
    
    boolean CheckRepetition(String b){
       String[] min = burti.getText().split(",");
       for(int i = 0; i<min.length; i++){
           if(min[i].equals(b)){
               return true;
           }
       }
       return false;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel burti;
    private javax.swing.JTextField input;
    private javax.swing.JButton minet;
    private javax.swing.JPanel panel;
    private javax.swing.JButton sakt;
    private javax.swing.JLabel vards;
    private javax.swing.JButton zimet;
    // End of variables declaration//GEN-END:variables
}