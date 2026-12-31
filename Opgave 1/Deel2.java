/*
 * Deel2.java:
 * - In dit programma geeft de gebruiker een geheel positief getal aan het programma.
 * - Het programma berekent vervolgens de som van alle even getallen van 1 tot
 *   en met het opgegeven getal. Ook wordt de som van alle oneven getallen
 *   van 1 tot en met het opgegeven getal berekend.
 * - Als laatste wordt het verschil tussen deze twee sommen berekend en geprint.
 */

import java.util.Scanner;

public class Deel2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Voer een geheel positief getal in: ");

        /* Wanneer er geen int als invoer wordt gegeven is de invoer onjuist. */
        if (!scanner.hasNextInt()) {
            System.out.println("Foutieve invoer!");
            return;
        }

        int invoer = scanner.nextInt();
        System.out.println("Je hebt ingevoerd: " + invoer);

        if (invoer == 0) {
            System.out.println("Nul is geen geldige invoer");
            return;
        }
        if (invoer < 0) {
            System.out.println("Dit is geen geheel positief getal");
            return;
        }

        long somOneven = somMetStapTwee(1, invoer);
        long somEven = somMetStapTwee(2, invoer);

        System.out.println("De som van oneven getallen tot en met " + invoer + " is " + somOneven);
        System.out.println("De som van   even getallen tot en met " + invoer + " is " + somEven);
        System.out.println("Het verschil tussen twee sommen is " + (somOneven - somEven));
    }

    /*
     * Telt start, start + 2, start + 4, ... tot en met het maximum bij elkaar op.
     * Er wordt met longs gerekend, omdat de som vanaf een invoer van ongeveer
     * 92680 niet meer in een int past.
     */
    static long somMetStapTwee(int start, int maximum) {
        long som = 0;
        for (long getal = start; getal <= maximum; getal += 2) {
            som += getal;
        }
        return som;
    }
}
