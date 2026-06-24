
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Combinations {

    private int[] count = new int[6];
    private int sum = 0;

    public Combinations(int[] dicePoints) {
        for (int i = 0; i < count.length; i++) {
            count[i] = 0;
        }
        for (int i = 0; i < dicePoints.length; i++) {
            count[dicePoints[i] - 1]++;
            sum += dicePoints[i];
        }
    }

    public int combination1() {
        return count[0] * 1;
    }

    public int combination2() {
        return count[1] * 2;
    }

    public int combination3() {
        return count[2] * 3;
    }

    public int combination4() {
        return count[3] * 4;
    }

    public int combination5() {
        return count[4] * 5;
    }

    public int combination6() {
        return count[5] * 6;
    }

    public int combination7() {
        for (int i = 0; i < count.length; i++) {
            if (count[i] >= 3) {
                return sum;
            }
        }
        return 0;
    }

    public int combination8() {
        for (int i = 0; i < count.length; i++) {
            if (count[i] >= 4) {
                return sum;
            }
        }
        return 0;
    }

    public int combination9() {
        for (int i = 0; i < count.length; i++) {
            if (count[i] == 3) {
                for (int j = 0; j < count.length; j++) {
                    if (count[j] == 2) {
                        return 25;
                    }
                }
            }
        }
        return 0;
    }

    public int combination10() {
        for (int i = 0; i < count.length - 3; i++) {
            if (count[i] >= 1 && count[i + 1] >= 1 && count[i + 2] >= 1 && count[i + 3] >= 1) {
                return 30;
            }
        }
        return 0;
    }

    public int combination11() {
        for (int i = 0; i < count.length - 4; i++) {
            if (count[i] >= 1 && count[i + 1] >= 1 && count[i + 2] >= 1 && count[i + 3] >= 1 && count[i + 4] >= 1) {
                return 40;
            }
        }
        return 0;
    }

    public int combination12() {
        for (int i = 0; i < count.length; i++) {
            if (count[i] >= 5) {
                return 50;
            }
        }
        return 0;
    }

    public int combination13() {
        return sum;
    }

    public int[] getPoints() {
        int[] points = new int[13];
        for (int i = 1; i < 14; i++) {
            try {
                Method method = Combinations.class.getDeclaredMethod("combination" + i);
                points[i - 1] = (Integer) method.invoke(this);
            } catch (NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException | InvocationTargetException ex) {
                Logger.getLogger(Combinations.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return points;
    }
}
