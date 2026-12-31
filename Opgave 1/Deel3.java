/*
 * Deel3.java:
 * - Dit programma speelt een interactief raadspelletje met de gebruiker.
 * - De gebruiker moet binnen 3 pogingen een random getal tussen 1 en 10 raden,
 *   dat door het programma is gegenereerd.
 * - Na elke poging geeft het programma aan of de gebruiker het goed geraden
 *   heeft of te hoog of te laag zit.
 */

import java.util.Random;
import java.util.Scanner;

public class Deel3 {
    private static final int MAXIMUM = 10;
    private static final String[] POGINGEN = {"Eerste", "Tweede", "Derde"};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int randomGetal = new Random().nextInt(MAXIMUM) + 1;

        System.out.println("Geef een getal tussen 1 en 10, je mag drie keer raden");

        for (int poging = 0; poging < POGINGEN.length; poging++) {
            if (!scanner.hasNextInt()) {
                System.out.println("Foutieve invoer!");
                return;
            }

            int invoer = scanner.nextInt();
            System.out.println(POGINGEN[poging] + " keer: " + invoer);

            if (invoer < 1 || invoer > MAXIMUM) {
                System.out.println("Getal was niet tussen 1 en 10, dan stop ik");
                return;
            }
            if (invoer == randomGetal) {
                System.out.println("U heeft gewonnen");
                return;
            }

            /* Na de laatste poging heeft een hint geen zin meer. */
            if (poging < POGINGEN.length - 1) {
                System.out.println(invoer > randomGetal ? "Te groot" : "Te klein");
            }
        }

        System.out.println("U heeft verloren");
        System.out.println("Het getal was: " + randomGetal);
    }
}
