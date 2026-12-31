/*
 * Dijkstra.java:
 * Het algoritme van Dijkstra berekent de snelste routes in een graaf. We beginnen
 * bij de bestemming en werken terug. Zo weten we na een berekening vanaf elke
 * vertex welke weg je moet nemen om zo snel mogelijk bij de bestemming te komen.
 * Bron: https://en.wikipedia.org/wiki/Dijkstra%27s_algorithm
 */

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

final class Dijkstra {

    private Dijkstra() {
    }

    /*
     * Berekent voor elke vertex de eerste weg van de snelste route naar de
     * bestemming. Vertices zonder route staan niet in het resultaat, net als de
     * bestemming zelf.
     */
    static Map<Graph.Vertex, Graph.Edge> berekenRoutes(Graph.Vertex bestemming) {
        Map<Graph.Vertex, Graph.Edge> routes = new HashMap<>();
        Map<Graph.Vertex, Double> tijden = new HashMap<>();
        Set<Graph.Vertex> bezocht = new HashSet<>();
        PriorityQueue<Kandidaat> wachtrij = new PriorityQueue<>();

        tijden.put(bestemming, 0.0);
        wachtrij.add(new Kandidaat(bestemming, 0.0));

        while (!wachtrij.isEmpty()) {
            Graph.Vertex huidige = wachtrij.poll().vertex;

            /*
             * Een vertex kan vaker in de wachtrij staan, als er later een snellere
             * route is gevonden. De snelste komt er het eerst uit, de rest slaan we over.
             */
            if (!bezocht.add(huidige)) {
                continue;
            }

            for (Graph.Edge edge : huidige.getEdges()) {
                Graph.Vertex buur = edge.other(huidige);
                double tijd = tijden.get(huidige) + edge.getWeight();

                /* Er is een snellere route gevonden vanaf deze buur. */
                if (tijd < tijden.getOrDefault(buur, Double.POSITIVE_INFINITY)) {
                    tijden.put(buur, tijd);
                    routes.put(buur, edge);
                    wachtrij.add(new Kandidaat(buur, tijd));
                }
            }
        }
        return routes;
    }

    /* Een vertex die nog bezocht moet worden, met de reistijd naar de bestemming. */
    private static class Kandidaat implements Comparable<Kandidaat> {
        private final Graph.Vertex vertex;
        private final double tijd;

        Kandidaat(Graph.Vertex vertex, double tijd) {
            this.vertex = vertex;
            this.tijd = tijd;
        }

        @Override
        public int compareTo(Kandidaat ander) {
            return Double.compare(tijd, ander.tijd);
        }
    }
}
