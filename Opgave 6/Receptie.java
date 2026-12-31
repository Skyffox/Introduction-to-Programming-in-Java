/*
 * Receptie.java:
 * De receptie maakt het hotel toegankelijk voor de gebruiker. Het hotel wordt
 * bestuurd door middel van commandos. Deze commandos zijn: help, checkin,
 * checkuit, status en stop.
 */

import java.util.Locale;
import java.util.Scanner;

class Receptie {
    private final Hotel hotel;
    private final Scanner scanner = new Scanner(System.in);

    Receptie(Hotel hotel) {
        this.hotel = hotel;
    }

    /* Het aantal kamers kan als argument worden meegegeven. */
    public static void main(String[] args) {
        Hotel hotel = null;
        try {
            hotel = Hotel.vanArgumenten(args);
        } catch (IllegalArgumentException e) {
            System.out.println("Ongeldig aantal kamers: " + args[0]);
            System.exit(1);
        }

        new Receptie(hotel).bedieningsPaneel();
    }

    /* Leest en verwerkt commandos totdat de gebruiker stopt of de invoer op is. */
    public void bedieningsPaneel() {
        System.out.println("Welkom bij het mainframe van " + hotel);
        System.out.println("Type 'help' voor een lijst van commandos.\n");

        boolean doorgaan = true;
        while (doorgaan) {
            System.out.print("Voer een commando in: ");
            doorgaan = scanner.hasNextLine() && verwerkCommando(scanner.nextLine());
        }
    }

    /* Voert een commando uit. Het resultaat is false als het programma moet stoppen. */
    private boolean verwerkCommando(String invoer) {
        switch (invoer.trim().toUpperCase(Locale.ROOT)) {
            case "HELP":
                printHelp();
                break;
            case "CHECKIN":
                checkIn();
                break;
            case "CHECKUIT":
                checkUit();
                break;
            case "STATUS":
                status();
                break;
            case "STOP":
                return false;
            default:
                System.out.println("Verkeerde invoer, type 'help' voor een lijst met commandos!");
        }
        return true;
    }

    private void printHelp() {
        System.out.println("LIJST VAN COMMANDOS:");
        System.out.println("    help                print het help menu");
        System.out.println("    checkin             commando om gasten in te checken");
        System.out.println("    checkuit            commando om gasten uit te checken");
        System.out.println("    status              geeft een overzicht van de status van alle kamers");
        System.out.println("    stop                stopt het programma");
    }

    /* Stelt een vraag en leest een getal in, het resultaat is -1 bij foute invoer. */
    private int vraagGetal(String vraag) {
        System.out.print(vraag);
        try {
            return scanner.hasNextLine() ? Integer.parseInt(scanner.nextLine().trim()) : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /* Checkt een nieuwe groep in, als er een geschikte kamer vrij is. */
    private void checkIn() {
        int aantal = vraagGetal("Hoeveel gasten? ");
        if (aantal < 1) {
            System.out.println("Dit is geen geldig aantal gasten.");
            return;
        }

        try {
            hotel.checkIn(aantal);
        } catch (GroepPastNietException e) {
            System.out.println(e.getMessage());
        }
    }

    /* Deze methode haalt de gasten uit een bepaalde kamer. */
    private void checkUit() {
        int kamernummer = vraagGetal("Welk kamernummer? ");
        if (kamernummer < 0 || kamernummer >= hotel.getAantalKamers()) {
            System.out.println("Deze kamer bestaat niet.");
            return;
        }
        hotel.checkUit(kamernummer);
    }

    /* Laat zien welke gasten er in welke kamers zitten en welke kamers leeg zijn. */
    private void status() {
        for (int i = 0; i < hotel.getAantalKamers(); i++) {
            Kamer kamer = hotel.getKamer(i);
            System.out.printf("Kamer %d (maximaal %d gasten)%n", i, kamer.getKamerGrootte());

            if (kamer.kamerLeeg()) {
                System.out.println("\tLeeg");
            }
            for (Gast gast : kamer.getGasten()) {
                System.out.println("\t" + gast);
            }
        }
    }
}
