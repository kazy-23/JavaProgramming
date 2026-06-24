
import static org.junit.Assert.assertEquals;
import org.junit.Test;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
/**
 *
 * @author ekazakevics
 */
public class Tester {

    Combinations comb1;
    Combinations comb2;

    public Tester() {
        comb1 = new Combinations(new int[]{1, 2, 3, 4, 5, 6});
    }

    @Test
    public void test1() {
        assertEquals(1, comb1.combination1());
        assertEquals(2, comb1.combination2());
        assertEquals(3, comb1.combination3());
        assertEquals(4, comb1.combination4());
        assertEquals(5, comb1.combination5());
        assertEquals(6, comb1.combination6());
        assertEquals(0, comb1.combination7());
        assertEquals(0, comb1.combination8());
        assertEquals(0, comb1.combination9());
        assertEquals(30, comb1.combination10());
        assertEquals(40, comb1.combination11());
        assertEquals(0, comb1.combination12());
        assertEquals(21, comb1.combination13());
    }
}
