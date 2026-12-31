/*
 * Breuk.java
 * - Deze klasse bevat alle methodes die we gaan toepassen op onze breuken.
 *   Dit zijn enkele simpele berekeningen zoals optellen en aftrekken.
 * - Een breuk is een getal met een teller en een noemer.
 * - De methodes worden aangeroepen in TestBreuken.java, daar staan ook de print
 *   statements.
 * - Breuken worden altijd vereenvoudigd opgeslagen, met het minteken in de
 *   teller. Een breuk met noemer nul is ongeldig, toString geeft dat aan.
 */

public class Breuk {
    private final int teller;
    private final int noemer;

    /*
     * Deelt de teller en de noemer door hun grootste gemene deler. Bij een
     * negatieve noemer is de deler ook negatief. Zo wisselen beide van teken en
     * komt het minteken in de teller terecht.
     */
    Breuk(int teller, int noemer) {
        int deler = berekenGgd(teller, noemer);

        /* Bij 0/0 is de deler nul, dan valt er niets te vereenvoudigen. */
        if (deler == 0) {
            deler = 1;
        }
        if (noemer < 0) {
            deler = -deler;
        }
        this.teller = teller / deler;
        this.noemer = noemer / deler;
    }

    /* Maakt een breuk van een geheel getal. */
    Breuk(int teller) {
        this(teller, 1);
    }

    /* Telt op door kruislings te vermenigvuldigen, zodat de noemer gelijk wordt. */
    Breuk telOp(Breuk breuk) {
        return new Breuk(teller * breuk.noemer + breuk.teller * noemer, noemer * breuk.noemer);
    }

    /* Trekt de meegegeven breuk van deze breuk af. */
    Breuk trekAf(Breuk breuk) {
        return new Breuk(teller * breuk.noemer - breuk.teller * noemer, noemer * breuk.noemer);
    }

    Breuk vermenigvuldig(Breuk breuk) {
        return new Breuk(teller * breuk.teller, noemer * breuk.noemer);
    }

    /* Deelt deze breuk door de meegegeven breuk: vermenigvuldig met het omgekeerde. */
    Breuk deel(Breuk breuk) {
        return vermenigvuldig(breuk.omgekeerdeBreuk());
    }

    /* Verwisselt de teller en de noemer. */
    Breuk omgekeerdeBreuk() {
        return new Breuk(noemer, teller);
    }

    /*
     * Berekent de grootste gemene deler met het algoritme van Euclides: vervang
     * (a, b) steeds door (b, rest van a / b), totdat de rest nul is. Het resultaat
     * is nooit negatief.
     */
    private static int berekenGgd(int a, int b) {
        while (b != 0) {
            int rest = a % b;
            a = b;
            b = rest;
        }
        return Math.abs(a);
    }

    /* Breuken zijn altijd vereenvoudigd, dus teller en noemer vergelijken is genoeg. */
    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Breuk)) {
            return false;
        }
        Breuk breuk = (Breuk) object;
        return teller == breuk.teller && noemer == breuk.noemer;
    }

    @Override
    public int hashCode() {
        return 31 * teller + noemer;
    }

    @Override
    public String toString() {
        if (noemer == 0) {
            return "Ongeldig, noemer kan niet nul zijn!";
        }
        if (noemer == 1) {
            return String.valueOf(teller);
        }
        return (teller < 0 ? "-" : "") + "(" + Math.abs(teller) + "/" + noemer + ")";
    }
}
