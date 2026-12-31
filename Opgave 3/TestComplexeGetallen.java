/*
 * TestComplexeGetallen.java:
 * - Hier staat de main methode voor ComplexGetal.java.
 * - Dit bestand bevat ook alle print statements die de antwoorden van de
 *   methodes uit ComplexGetal.java zullen printen.
 */

public class TestComplexeGetallen {
    public static void main(String[] args) {
        /*
         * De eerste twee getallen staan voor het reële deel van het complexe
         * getal en de laatste twee voor het imaginaire deel.
         */
        ComplexGetal getal1 = new ComplexGetal(1, 2, 5, 3);
        ComplexGetal getal2 = new ComplexGetal(9, 2, 7, 3);

        System.out.println("Complex getal 1:    " + getal1);
        System.out.println("Complex getal 2:    " + getal2);
        System.out.println("Optellen:           " + getal1.telOp(getal2));
        System.out.println("Aftrekken:          " + getal1.trekAf(getal2));
        System.out.println("Vermenigvuldigen:   " + getal1.vermenigvuldig(getal2));
        System.out.println("Delen:              " + getal1.deel(getal2));
        System.out.println("Omgekeerde:         " + getal1.omgekeerde());
        System.out.println("Gelijk:             " + getal1.equals(getal2));
    }
}
