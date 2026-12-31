/*
 * Opgave2.java:
 * - Dit programma vraagt de gebruiker om een zin die vervolgens gefilterd
 *   gaat worden. Dat houdt in dat alle leestekens verwijderd moeten worden. Alleen
 *   de karakters a t/m z, de cijfers 0 t/m 9 en de spatie zullen overblijven.
 *   Ook zet het programma alle hoofdletters om naar kleine letters.
 *   Ten slotte moet de gefilterde zin op het scherm getoond worden en wanneer
 *   de zin langer is dan 80 karakters moeten alleen de eerste 80 karakters van
 *   de zin geprint worden.
 * - Daarna zal het programma een aantal statistieken laten zien van de gefilterde
 *   zin en de ongefilterde zin. Zoals het aantal woorden, het aantal klinkers en
 *   aantal karakters.
 * - Verder moet het programma bepalen of de ingevoerde zin een palindroom is.
 *   Dit houdt in dat wanneer je de zin omdraait en de leestekens en spaties
 *   niet mee rekent, er precies dezelfde zin uit moet komen.
 * - In de laatste stap maakt het programma een grafische weergave van de
 *   frequentie van de karakters van de gefilterde zin, door middel van een
 *   staafdiagram.
 */

import java.util.Scanner;

public class Opgave2 {
    /* Alle karakters die na het filteren over kunnen blijven. */
    private static final String KARAKTERS = "abcdefghijklmnopqrstuvwxyz0123456789 ";

    /* De y telt hier ook als klinker. */
    private static final String KLINKERS = "aeiouy";

    /* Het aantal regels van het staafdiagram. */
    private static final int DIAGRAM_HOOGTE = 10;

    public static void main(String[] args) {
        String invoer = vraagZin("Geef een zin: ");
        if (invoer == null) {
            return;
        }
        String gefilterd = filtreerZin(invoer);

        System.out.println("Ongefilterd: \n" + invoer);
        System.out.println("Lengte ongefilterde zin: " + invoer.length() + " karakters");
        System.out.printf("Gefilterd: %n%.80s%n", gefilterd);
        System.out.println("Aantal klinkers:    " + telKlinkers(gefilterd));
        System.out.println("Aantal woorden:     " + telWoorden(gefilterd));
        System.out.println("Palindroom?         " + isPalindroom(gefilterd));
        System.out.println("Aantal tekens:      " + gefilterd.length());

        printStaafdiagram(telFrequenties(gefilterd), DIAGRAM_HOOGTE);
    }

    /*
     * In deze methode wordt de gebruiker gevraagd een zin in te voeren. Wanneer
     * er niets wordt ingevoerd wordt de vraag opnieuw gesteld. Als er helemaal
     * geen invoer meer kan komen (einde van het bestand) is het resultaat null.
     */
    static String vraagZin(String vraag) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(vraag);
        while (scanner.hasNextLine()) {
            String zin = scanner.nextLine().trim();
            if (!zin.isEmpty()) {
                return zin;
            }
            System.out.println("Geen invoer!");
            System.out.println(vraag);
        }
        return null;
    }

    /* Zet hoofdletters om en houdt alleen a t/m z, 0 t/m 9 en de spatie over. */
    static String filtreerZin(String zin) {
        StringBuilder gefilterd = new StringBuilder();
        for (char c : zin.toCharArray()) {
            char klein = Character.toLowerCase(c);
            if (KARAKTERS.indexOf(klein) >= 0) {
                gefilterd.append(klein);
            }
        }
        return gefilterd.toString();
    }

    static int telKlinkers(String zin) {
        int klinkers = 0;
        for (char c : zin.toCharArray()) {
            if (KLINKERS.indexOf(c) >= 0) {
                klinkers++;
            }
        }
        return klinkers;
    }

    /* Telt de woorden, meerdere spaties achter elkaar tellen als een spatie. */
    static int telWoorden(String zin) {
        String zonderRand = zin.trim();
        return zonderRand.isEmpty() ? 0 : zonderRand.split(" +").length;
    }

    /*
     * Vergelijkt de letters van buiten naar binnen: de eerste met de laatste, de
     * tweede met de een-na-laatste, enzovoort. Alles behalve de letters a t/m z
     * wordt eerst weggehaald, ook cijfers. Een zin zonder letters is geen palindroom.
     */
    static boolean isPalindroom(String zin) {
        String letters = zin.replaceAll("[^a-z]", "");
        int voor = 0;
        int achter = letters.length() - 1;

        while (voor < achter) {
            if (letters.charAt(voor++) != letters.charAt(achter--)) {
                return false;
            }
        }
        return !letters.isEmpty();
    }

    /*
     * Telt hoe vaak elk karakter voorkomt. De teller op plek i hoort bij het
     * karakter op plek i in KARAKTERS. De zin moet al gefilterd zijn.
     */
    static int[] telFrequenties(String zin) {
        int[] frequenties = new int[KARAKTERS.length()];
        for (char c : zin.toCharArray()) {
            frequenties[KARAKTERS.indexOf(c)]++;
        }
        return frequenties;
    }

    /*
     * Print het staafdiagram van boven naar beneden. Als de hoogste staaf niet
     * past, staat elk sterretje voor meerdere karakters (de stapgrootte).
     */
    static void printStaafdiagram(int[] frequenties, int hoogte) {
        int max = 0;
        for (int frequentie : frequenties) {
            max = Math.max(max, frequentie);
        }
        int stapgrootte = Math.max(1, (int) Math.ceil(max / (double) hoogte));

        System.out.println("----------------------------------------------------");
        System.out.println("Frequenties van alle karakters (_ is de spatie)");
        System.out.println("----------------------------------------------------");

        /* Rij 0 is de onderste rij. Een staaf komt tot een rij als hij hoger is dan die rij. */
        for (int rij = hoogte - 1; rij >= 0; rij--) {
            StringBuilder regel = new StringBuilder();
            for (int frequentie : frequenties) {
                regel.append(frequentie > rij * stapgrootte ? "* " : "  ");
            }
            System.out.println(regel);
        }
        System.out.println(KARAKTERS.replace(' ', '_').replaceAll("(.)", "$1 "));
        System.out.println("max: " + max + ", elk sterretje staat voor " + stapgrootte);
    }
}
