/*
 * Deel4.java:
 * - Dit programma berekent een reeks van de zogenaamde Lucas-getallen.
 * - De gebruiker bepaalt hoeveel getallen het programma print door een geheel
 *   positief getal in te voeren.
 * - De reeks van Lucas-getallen wordt gemaakt door telkens de laatste twee
 *   getallen uit de reeks bij elkaar op te tellen. Waarbij de eerste twee
 *   getallen in de reeks respectievelijk 2 en 1 zijn.
 */

import java.util.Scanner;

public class Deel4 {
    /* Het 46e Lucas-getal past niet meer in een int. */
    private static final int MAX_AANTAL = 45;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Geef een natuurlijk getal: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Foutieve invoer!");
            return;
        }

        int invoer = scanner.nextInt();
        System.out.println("Je hebt ingevoerd: " + invoer);

        if (invoer > MAX_AANTAL) {
            System.out.println("Getal te groot, past niet");
        } else if (invoer < 0) {
            System.out.println("Foutieve invoer!");
        } else if (invoer == 0) {
            System.out.println("Een reeks kan niet uit nul getallen bestaan");
        } else {
            System.out.println("De eerste " + invoer + " Lucas-getallen:");
            printLucasGetallen(invoer);
        }
    }

    /* Print het gevraagde aantal Lucas-getallen, gescheiden door spaties. */
    static void printLucasGetallen(int aantal) {
        int huidige = 2;
        int volgende = 1;

        for (int i = 0; i < aantal; i++) {
            System.out.print(huidige + " ");
            int som = huidige + volgende;
            huidige = volgende;
            volgende = som;
        }
        System.out.println();
    }
}
