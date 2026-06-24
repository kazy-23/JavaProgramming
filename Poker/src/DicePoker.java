
import javax.swing.JButton;

public class DicePoker extends javax.swing.JFrame {

    Dice kaulini[] = new Dice[5];
    JButton[][] buttons = new JButton[13][2];
    boolean[][] isSelected;
    int player, moves, diceThrows;
    int[] cPoints;
    int[] sum, bonus;
    String[] names = {"Ones", "Twos", "Threes", "Fours", "Fives", "Sixes", "Three Of A Kind", "Four Of A Kind", "Full House", "Small Straight", "Large Straight", "Yahtzee", "Chance"};

    public DicePoker() {
        initComponents();
        makeBoard();
        startGame();
    }

    void makeBoard() {
        for (int i = 0; i < kaulini.length; i++) {
            kaulini[i] = new Dice();
            kaulinuPlake.add(kaulini[i], new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20 + i * 50, 40, 40));
        }
        for (int j = 0; j < 2; j++) {
            for (int i = 0; i < 13; i++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setName(j + " " + i);
                buttons[i][j].addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent evt) {
                        clickCombination(evt);
                    }
                });
                if (j == 0) {
                    Player1.add(buttons[i][j], new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10 + i * 40, 150, 30));
                } else {
                    Player2.add(buttons[i][j], new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10 + i * 40, 150, 30));
                }
            }
        }

    }

    void startGame() {
        isSelected = new boolean[13][2];
        cPoints = new int[2];
        for (int j = 0; j < 2; j++) {
            for (int i = 0; i < 13; i++) {
                buttons[i][j].setEnabled(true);
                buttons[i][j].setText(names[i]);
            }
        }
        player = 0;
        mest.setText("Throw for Player " + player);
        diceThrows = 3;
        moveCount.setText("Throws: " + diceThrows);
        Player2.setVisible(false);
    }

    void nextMove() {

        if (player == 0) {
            player = 1;
            Player1.setVisible(false);
            Player2.setVisible(true);
        } else {
            player = 0;
            Player1.setVisible(true);
            Player2.setVisible(false);
        }
        mest.setText("Throw for Player " + player);

    }

    void clickCombination(java.awt.event.ActionEvent evt) {
        JButton src = (JButton) evt.getSource();
        src.setEnabled(false);
        String[] buttonNr = src.getName().split(" ");
        int j = Integer.parseInt(buttonNr[0]);
        int i = Integer.parseInt(buttonNr[1]);
        System.out.println("Player " + j + " pressed " + i);

        String[] textOf = src.getText().split(" ");
        int points = Integer.parseInt(textOf[textOf.length - 1]);
        cPoints[player] += points;
        if (player == 0) {
            jPlayer0.setText("Player 0: " + cPoints[0]);
        } else {
            jPlayer1.setText("Player 1: " + cPoints[1]);
        }

        nextMove();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        kaulinuPlake = new javax.swing.JPanel();
        mest = new javax.swing.JButton();
        moveCount = new javax.swing.JLabel();
        Player2 = new javax.swing.JPanel();
        Player1 = new javax.swing.JPanel();
        jPlayer0 = new javax.swing.JLabel();
        jPlayer1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        kaulinuPlake.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        mest.setText("Throw");
        mest.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mestActionPerformed(evt);
            }
        });
        kaulinuPlake.add(mest, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 280, -1, -1));

        moveCount.setText("Moves: 0");
        kaulinuPlake.add(moveCount, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 310, -1, -1));

        Player2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Player1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPlayer0.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        jPlayer0.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPlayer0.setText("Player 0");

        jPlayer1.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        jPlayer1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPlayer1.setText("Player 1");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Player1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPlayer0, javax.swing.GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(kaulinuPlake, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Player2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPlayer1, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPlayer1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Player2, javax.swing.GroupLayout.DEFAULT_SIZE, 487, Short.MAX_VALUE)
                        .addGap(2, 2, 2))
                    .addComponent(kaulinuPlake, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPlayer0, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Player1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void mestActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mestActionPerformed
        if (diceThrows <= 0) {
            return;
        }
        diceThrows--;
        moveCount.setText("Throws: " + diceThrows);
        GetPoints();
    }//GEN-LAST:event_mestActionPerformed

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
            java.util.logging.Logger.getLogger(DicePoker.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DicePoker.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DicePoker.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DicePoker.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DicePoker().setVisible(true);

            }
        });
    }
    
    void GetPoints(){
        int[] gPoints = new int[5];
        for (int i = 0; i < kaulini.length; i++) {
            if (!kaulini[i].getModel().isSelected()) {
                kaulini[i].throwDices();
            }
            gPoints[i] = kaulini[i].getN();
        }
        Combinations cs = new Combinations(gPoints);
        int[] points = cs.getPoints();
        for (int i = 0; i < points.length; i++) {
            buttons[i][player].setText(names[i] + " " + points[i]);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Player1;
    private javax.swing.JPanel Player2;
    private javax.swing.JLabel jPlayer0;
    private javax.swing.JLabel jPlayer1;
    private javax.swing.JPanel kaulinuPlake;
    private javax.swing.JButton mest;
    private javax.swing.JLabel moveCount;
    // End of variables declaration//GEN-END:variables
}
