/*
 * TestPolynoom.java:
 * In dit bestand staan de JUnit tests voor de polynomen. Alle operaties worden
 * getest, net als het printen, vergelijken en inlezen van polynomen.
 */

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import java.io.File;
import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

public class TestPolynoom {

    @Test
    public void toStringTest() {
        assertEquals("4.0 x^8 + 3.0 x^3", new Polynoom(4, 8, 3, 3).toString());
        assertEquals("-x^2 + x - 2.0", new Polynoom(-1, 2, 1, 1, -2, 0).toString());
        assertEquals("1.0E-5 x", new Polynoom(0.00001, 1).toString());
        assertEquals("0", new Polynoom().toString());
    }

    @Test
    public void equalsTest() {
        assertEquals(new Polynoom(1, 2), new Polynoom(1, 2));
        assertEquals(new Polynoom(1, 2).hashCode(), new Polynoom(1, 2).hashCode());
        assertNotEquals(new Polynoom(1, 2), new Polynoom(2, 1));
    }

    @Test
    public void vereenvoudigTest() {
        assertEquals(new Polynoom(3, 1, 2, 0), new Polynoom(2, 0, 1, 1, 0, 5, 2, 1));
    }

    @Test
    public void telopTest() {
        assertEquals(new Polynoom(1, 2, 2, 1, 2, 0), new Polynoom(1, 1, 2, 0).telop(new Polynoom(1, 2, 1, 1)));
    }

    @Test
    public void trekafTest() {
        assertEquals(new Polynoom(-1, 2, 2, 0), new Polynoom(1, 1, 2, 0).trekaf(new Polynoom(1, 2, 1, 1)));
        assertEquals(new Polynoom(), new Polynoom(1, 2).trekaf(new Polynoom(1, 2)));
    }

    @Test
    public void vermenigvuldigTest() {
        assertEquals(new Polynoom(1, 2, -1, 0), new Polynoom(1, 1, 1, 0).vermenigvuldig(new Polynoom(1, 1, -1, 0)));
    }

    @Test
    public void differentieerTest() {
        assertEquals(new Polynoom(6, 1, 1, 0), new Polynoom(3, 2, 1, 1, 7, 0).differentieer());
        assertEquals(new Polynoom(), new Polynoom(5, 0).differentieer());
    }

    @Test
    public void integreerTest() {
        assertEquals(new Polynoom(1, 3, 2, 1, 1, 0), new Polynoom(3, 2, 2, 0).integreer());
    }

    @Test(expected = IllegalArgumentException.class)
    public void onbekendBestandTest() {
        new Polynoom(new File("bestaat-niet.txt"));
    }

    /* Voert alle tests uit en laat zien welke tests er zijn gefaald. */
    public static void main(String[] args) {
        System.out.println("Opgave 5 Tester\n---------------");

        Result result = JUnitCore.runClasses(TestPolynoom.class);

        if (result.wasSuccessful()) {
            System.out.println("Hoera, alle tests zijn geslaagd!");
        } else {
            System.out.println("Aantal fouten opgetreden: " + result.getFailureCount());
            for (Failure failure : result.getFailures()) {
                System.out.println(failure);
            }
        }

        System.out.println("\nAantal tests uitgevoerd: " + result.getRunCount());
        System.out.println("Het uitvoeren van de tests duurde " + (result.getRunTime() / 1000.0) + " seconden.");
    }
}
