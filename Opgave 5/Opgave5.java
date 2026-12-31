/*
 * Opgave5.java:
 * In dit bestand worden een of twee polynomen ingelezen en worden de gevraagde
 * operaties op deze polynomen uitgevoerd. Een polynoom is in de wiskunde een
 * uitdrukking van een coefficient met een variabele die meerdere machten heeft,
 * dat betekent dat een polynoom termen met verschillende machten bevat. Een paar
 * is een term van onze veelterm, deze bevat dus een coefficient en een macht.
 */

import java.io.File;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;

class Opgave5 {

    public static void main(String[] args) {
        try {
            CommandLine cmd = new DefaultParser().parse(maakOpties(), args);
            String[] bestanden = cmd.getArgs();

            if (bestanden.length < 1 || bestanden.length > 2) {
                throw new IllegalArgumentException("Het aantal bestanden moet een of twee zijn.");
            }

            /* De tweede polynoom is optioneel. */
            Polynoom polynoom1 = new Polynoom(new File(bestanden[0]));
            Polynoom polynoom2 = bestanden.length == 2 ? new Polynoom(new File(bestanden[1])) : null;

            System.out.println("Polynoom 1: " + polynoom1);
            if (polynoom2 != null) {
                System.out.println("Polynoom 2: " + polynoom2);
            }
            verwerkOpties(cmd, polynoom1, polynoom2);
        } catch (ParseException | IllegalArgumentException error) {
            System.out.println("Daar ging iets mis: " + error.getMessage());
            System.exit(1);
        }
    }

    /* Dit zijn alle mogelijke operaties die kunnen worden uitgevoerd. */
    private static Options maakOpties() {
        Options opties = new Options();
        opties.addOption("o", "optellen", false, "Tel de polynomen bij elkaar op");
        opties.addOption("a", "aftrekken", false, "Trek de polynomen van elkaar af");
        opties.addOption("v", "vermenigvuldigen", false, "Vermenigvuldig beide polynomen");
        opties.addOption("d", "differentieer", false, "Differentieer de eerste polynoom");
        opties.addOption("i", "integreer", false, "Integreer de eerste polynoom");
        return opties;
    }

    /*
     * Voert alle gevraagde operaties uit. Als de tweede polynoom niet bestaat
     * kunnen sommige operaties niet worden uitgevoerd.
     */
    private static void verwerkOpties(CommandLine cmd, Polynoom polynoom1, Polynoom polynoom2) {
        if (cmd.hasOption("optellen")) {
            if (polynoom2 != null) {
                System.out.println("Som: " + polynoom1.telop(polynoom2));
            } else {
                System.out.println("Polynoom 2 nodig om op te tellen!");
            }
        }
        if (cmd.hasOption("aftrekken")) {
            if (polynoom2 != null) {
                System.out.println("Verschil: " + polynoom1.trekaf(polynoom2));
            } else {
                System.out.println("Polynoom 2 nodig om af te trekken!");
            }
        }
        if (cmd.hasOption("vermenigvuldigen")) {
            if (polynoom2 != null) {
                System.out.println("Product: " + polynoom1.vermenigvuldig(polynoom2));
            } else {
                System.out.println("Polynoom 2 nodig om te vermenigvuldigen!");
            }
        }
        if (cmd.hasOption("differentieer")) {
            System.out.println("Polynoom 1 gedifferentieerd: " + polynoom1.differentieer());
        }
        if (cmd.hasOption("integreer")) {
            System.out.println("Polynoom 1 geintegreerd: " + polynoom1.integreer());
        }
    }
}
