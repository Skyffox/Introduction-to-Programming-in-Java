/*
 * Verkeer.java:
 * Het verkeer bestaat uit een kaart (de graaf) en alle voertuigen die daar op
 * rijden. Deze klasse leest de kaart in, laat de voertuigen rijden en houdt de
 * statistieken bij. Het tekenen gebeurt in Simulation.java.
 */

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Verkeer {
    /*
     * De drie soorten regels in een kaart:
     *   vertex <naam> <x> <y>              een kruispunt, met de positie in pixels
     *   edge <naam> <naam> <snelheid>      een weg, met de snelheid in meter per seconde
     *   vehicle <oorsprong> <bestemming>   een voertuig
     * Lege regels en regels die beginnen met # worden overgeslagen.
     */
    private static final Pattern VERTEX =
        Pattern.compile("vertex (\\w+)\\s+(\\d*\\.?\\d+)\\s+(\\d*\\.?\\d+)");
    private static final Pattern EDGE =
        Pattern.compile("edge (\\w+)\\s+(\\w+)\\s+(\\d*\\.?\\d+)");
    private static final Pattern VEHICLE =
        Pattern.compile("vehicle (\\w+)\\s+(\\w+)");

    private final Graph graph = new Graph();
    private final List<Vehicle> onderweg = new ArrayList<>();
    private final List<Vehicle> aangekomen = new ArrayList<>();
    private int zonderRoute = 0;

    Verkeer(File kaart) throws IOException {
        leesKaart(kaart);
    }

    /*
     * Leest de vertices, wegen en voertuigen in. De voertuigen worden als laatste
     * aangemaakt, omdat ze meteen hun route opzoeken.
     */
    private void leesKaart(File kaart) throws IOException {
        List<Matcher> voertuigen = new ArrayList<>();

        try (Scanner scanner = new Scanner(kaart, "UTF-8")) {
            while (scanner.hasNextLine()) {
                String regel = scanner.nextLine().trim();
                Matcher vertex = VERTEX.matcher(regel);
                Matcher edge = EDGE.matcher(regel);
                Matcher vehicle = VEHICLE.matcher(regel);

                if (vertex.matches()) {
                    graph.addVertex(vertex.group(1), Double.parseDouble(vertex.group(2)),
                        Double.parseDouble(vertex.group(3)));
                } else if (edge.matches()) {
                    graph.addEdge(zoekVertex(edge.group(1)), zoekVertex(edge.group(2)),
                        Double.parseDouble(edge.group(3)));
                } else if (vehicle.matches()) {
                    voertuigen.add(vehicle);
                } else if (!regel.isEmpty() && !regel.startsWith("#")) {
                    throw new IllegalArgumentException("Ongeldige regel in de kaart: " + regel);
                }
            }
        }

        for (Matcher vehicle : voertuigen) {
            voegVoertuigToe(new Vehicle(zoekVertex(vehicle.group(1)), zoekVertex(vehicle.group(2))));
        }
    }

    private Graph.Vertex zoekVertex(String naam) {
        Graph.Vertex vertex = graph.getVertex(naam);
        if (vertex == null) {
            throw new IllegalArgumentException("Onbekende vertex in de kaart: " + naam);
        }
        return vertex;
    }

    /* Voertuigen die al op hun bestemming zijn, doen niet mee. */
    private void voegVoertuigToe(Vehicle voertuig) {
        if (!voertuig.heeftRoute()) {
            zonderRoute++;
        } else if (!voertuig.reachedDestination()) {
            onderweg.add(voertuig);
        }
    }

    /* Zet voor elk voertuig een stap en haal de aangekomen voertuigen van de weg. */
    public void step() {
        Iterator<Vehicle> iterator = onderweg.iterator();
        while (iterator.hasNext()) {
            Vehicle voertuig = iterator.next();
            voertuig.step();
            if (voertuig.reachedDestination()) {
                iterator.remove();
                aangekomen.add(voertuig);
            }
        }
    }

    public boolean isKlaar() {
        return onderweg.isEmpty();
    }

    public Graph getGraph() {
        return graph;
    }

    public List<Vehicle> getOnderweg() {
        return onderweg;
    }

    /* Geeft een overzicht van alle voertuigen die zijn aangekomen. */
    public String getStatistieken() {
        double totaleTijd = 0;
        double langsteTijd = 0;
        double afstand = 0;
        int kruispunten = 0;

        for (Vehicle voertuig : aangekomen) {
            double tijd = Simulation.framesToSeconds(voertuig.getReistijd());
            totaleTijd += tijd;
            langsteTijd = Math.max(langsteTijd, tijd);
            afstand += Simulation.pixelsToMeters(voertuig.getTotaleAfstand());
            kruispunten += voertuig.getAantalKruispunten();
        }

        /* Minstens 1, zodat we niet door nul delen als er geen voertuigen zijn. */
        int aantal = Math.max(1, aangekomen.size());
        return String.format(Locale.ROOT,
            "Aangekomen voertuigen:         %d%n"
            + "Voertuigen zonder route:       %d%n"
            + "Gemiddelde reistijd:           %.1f seconden%n"
            + "Langste reistijd:              %.1f seconden%n"
            + "Gemiddelde afstand:            %.1f kilometer%n"
            + "Gemiddeld aantal kruispunten:  %.1f",
            aangekomen.size(), zonderRoute, totaleTijd / aantal, langsteTijd,
            afstand / aantal / 1000, (double) kruispunten / aantal);
    }
}
