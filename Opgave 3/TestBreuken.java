/*
 * TestBreuken.java:
 * - Hier staat de main methode voor Breuk.java.
 * - Dit bestand bevat ook alle print statements die de antwoorden van de
 *   methodes uit Breuk.java zullen printen.
 */

public class TestBreuken {
    public static void main(String[] args) {
        Breuk breuk1 = new Breuk(2, 5);
        Breuk breuk2 = new Breuk(4, 5);

        System.out.println("Breuk 1 is:         " + breuk1);
        System.out.println("Breuk 2 is:         " + breuk2);
        System.out.println("Optellen:           " + breuk1.telOp(breuk2));
        System.out.println("Aftrekken:          " + breuk1.trekAf(breuk2));
        System.out.println("Vermenigvuldigen:   " + breuk1.vermenigvuldig(breuk2));
        System.out.println("Delen:              " + breuk1.deel(breuk2));
        System.out.println("Omgekeerde:         " + breuk1.omgekeerdeBreuk() + " en "
            + breuk2.omgekeerdeBreuk());
        System.out.println("Gelijk:             " + breuk1.equals(breuk2));
    }
}
