
import java.awt.Graphics;
import java.util.Random;
import javax.swing.JToggleButton;

public class Dice extends JToggleButton {

    private int n;
    private Random rand;

    public Dice() {
        rand = new Random();
        n = rand.nextInt(6) + 1;
        this.setSize(40, 40);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        if(n == 1 || n == 3 || n == 5) g.fillOval(15, 15, 10, 10); //centrs
        if(n == 2 || n == 3 || n == 4 || n == 5 || n == 6) g.fillOval(25, 5, 10, 10); // labais augšējais
        if(n == 2 || n == 3 || n == 4 || n == 5 || n == 6) g.fillOval(5, 25, 10, 10); // kreisais apakšējais
        if(n == 4 || n == 5 || n == 6) g.fillOval(25, 25, 10, 10); // labais apakšējais
        if(n == 4 || n == 5 || n == 6) g.fillOval(5, 5, 10, 10); // kreisais augšējais
        if(n == 6) g.fillOval(25, 15, 10, 10); // labais vidējasi
        if(n == 6) g.fillOval(5, 15, 10, 10); // kreisais vidējais
    }

    public void throwDices() {
        n = rand.nextInt(6) + 1;
        repaint();
    }

    public int getN() {
        return n;
    }
}
