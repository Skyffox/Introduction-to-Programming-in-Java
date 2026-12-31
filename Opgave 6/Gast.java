/*
 * Gast.java:
 * In dit bestand wordt een gast object aangemaakt. De voornaam en achternaam van
 * deze gast worden daarna random gekozen uit een lijst van namen.
 */

import java.util.Random;

public class Gast {
    private static final Random RANDOM = new Random();

    /* Een string array met de voornamen van de gasten. */
    private static final String[] VOORNAMEN = {
        "Adam", "Sofie", "Johan", "Yuri", "Marie", "Fred", "Lisa", "Robin",
        "Claartje", "Freek", "Piet", "Pietje", "Erik", "Bas", "Pavlov", "Igor",
        "Ivan", "Geertje", "Klaas", "Snorri", "Anna", "Lotte", "Sara", "Roos",
        "Noor", "Thor", "Jean", "Karel", "Dick", "Richard", "Dzjengis", "Emma",
        "Howard Phillips", "Peter", "Sint", "Albert", "Dirk Jan", "Taylor",
        "Linus", "James", "Bjarne", "Jurriaan", "Jan-Klaassen"
    };

    /* Een string array met de achternamen van de gasten. */
    private static final String[] ACHTERNAMEN = {
        "de Vries", "Smit", "Petersen", "Vonk", "Janssen", "Klaassen",
        "de Trompetter", "Baantjes", "de Jong", "Sanchez", "Bakker", "Eggertsson",
        "Sturluson", "Valjean", "de Grote", "Precies", "Khan", "Snorremans",
        "de Cock met C-O-C-K", "Stallman", "Lovecraft", "Erklaas", "Gagarin",
        "Einstein", "Heijn", "de Geer", "Swift", "Torvalds", "Gosling",
        "Stroustrup"
    };

    private final String voornaam;
    private final String achternaam;

    Gast(String voornaam, String achternaam) {
        this.voornaam = voornaam;
        this.achternaam = achternaam;
    }

    /* Maakt een gast met een willekeurige voornaam en achternaam. */
    Gast() {
        this(kies(VOORNAMEN), kies(ACHTERNAMEN));
    }

    private static String kies(String[] namen) {
        return namen[RANDOM.nextInt(namen.length)];
    }

    /* De toString die de volledige naam van de gast returnt. */
    @Override
    public String toString() {
        return voornaam + " " + achternaam;
    }
}
