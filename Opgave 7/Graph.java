/*
 * Graph.java:
 * Een graaf bestaat uit vertices (kruispunten) en edges (wegen). Alle wegen zijn
 * in beide richtingen te gebruiken. De graaf houdt ook de routing tabellen bij,
 * waarin staat via welke weg een voertuig het snelst bij zijn bestemming komt.
 */

import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class Graph implements GraphInterface {
    private final Map<String, Vertex> vertices = new LinkedHashMap<>();
    private final List<Edge> edges = new ArrayList<>();

    /* Per bestemming: de weg die je vanaf elke vertex moet nemen. */
    private final Map<Vertex, Map<Vertex, Edge>> routes = new HashMap<>();

    @Override
    public void addVertex(String name, double x, double y) {
        addVertex(name, new Vertex(x, y));
    }

    @Override
    public void addVertex(String name, Graph.Vertex vertex) {
        vertices.put(name, vertex);
    }

    @Override
    public void addEdge(String name1, String name2, double speed) {
        addEdge(getVertex(name1), getVertex(name2), speed);
    }

    /* Voegt een weg toe. De routing tabellen kloppen dan niet meer, dus die vervallen. */
    @Override
    public void addEdge(Graph.Vertex origin, Graph.Vertex destination, double speed) {
        Edge edge = new Edge(origin, destination, speed);
        if (!edges.contains(edge)) {
            edges.add(edge);
            origin.addEdge(edge);
            destination.addEdge(edge);
            routes.clear();
        }
    }

    @Override
    public Graph.Vertex getVertex(String name) {
        return vertices.get(name);
    }

    @Override
    public Collection<Graph.Vertex> getVertices() {
        return vertices.values();
    }

    @Override
    public Collection<Graph.Edge> getEdges() {
        return edges;
    }

    /* Berekent de routing tabel voor een bestemming, als dat nog niet gebeurd is. */
    private Map<Vertex, Edge> getRoutes(Vertex destination) {
        return routes.computeIfAbsent(destination, Dijkstra::berekenRoutes);
    }

    /* Een kruispunt op de kaart, met alle wegen die erop uitkomen. */
    class Vertex implements VertexInterface {
        private final double x;
        private final double y;
        private final List<Edge> edges = new ArrayList<>();

        Vertex(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public Collection<Graph.Edge> getEdges() {
            return edges;
        }

        @Override
        public void addEdge(Graph.Edge edge) {
            if (!edges.contains(edge)) {
                edges.add(edge);
            }
        }

        @Override
        public double distance(Graph.Vertex that) {
            return asPoint().distance(that.asPoint());
        }

        /*
         * Geeft de eerste weg van de snelste route naar de bestemming. Dit is null
         * als er geen route is, of als deze vertex zelf de bestemming is.
         */
        @Override
        public Graph.Edge getNextEdge(Graph.Vertex destination) {
            return getRoutes(destination).get(this);
        }

        @Override
        public Rectangle2D asRect() {
            return new Rectangle2D.Double(x - 5, y - 5, 10, 10);
        }

        @Override
        public Point2D asPoint() {
            return new Point2D.Double(x, y);
        }
    }

    /* Een weg tussen twee vertices. */
    class Edge implements EdgeInterface {
        private final Vertex een;
        private final Vertex twee;

        /* De maximumsnelheid in meter per seconde. */
        private final double speed;

        Edge(Vertex een, Vertex twee, double speed) {
            this.een = een;
            this.twee = twee;
            this.speed = speed;
        }

        @Override
        public double getLength() {
            return een.distance(twee);
        }

        @Override
        public double getMaxSpeed() {
            return speed;
        }

        /*
         * De reistijd over deze weg. De lengte is in pixels en de snelheid in meter
         * per seconde, dus dit zijn geen seconden. Voor het vergelijken van routes
         * maakt dat niet uit.
         */
        @Override
        public double getWeight() {
            return getLength() / getMaxSpeed();
        }

        @Override
        public Line2D asLine() {
            return new Line2D.Double(een.asPoint(), twee.asPoint());
        }

        /* Geeft het andere uiteinde van de weg, of null als one niet aan deze weg ligt. */
        @Override
        public Graph.Vertex other(Graph.Vertex one) {
            if (one.equals(een)) {
                return twee;
            }
            return one.equals(twee) ? een : null;
        }

        @Override
        public boolean contains(Graph.Vertex vertex) {
            return vertex.equals(een) || vertex.equals(twee);
        }

        /*
         * De weg A->B is dezelfde als de weg B->A, zolang de maximumsnelheid gelijk
         * is. Sommige kaarten hebben twee wegen met een verschillende snelheid
         * tussen dezelfde vertices. Die blijven allebei bestaan, zodat voertuigen
         * de snelste kunnen kiezen.
         */
        @Override
        public boolean equals(Object other) {
            if (!(other instanceof Edge)) {
                return false;
            }
            Edge that = (Edge) other;
            return speed == that.speed
                && (een.equals(that.een) && twee.equals(that.twee)
                || een.equals(that.twee) && twee.equals(that.een));
        }

        /* De volgorde van de vertices mag niet uitmaken, vandaar de optelling. */
        @Override
        public int hashCode() {
            return een.hashCode() + twee.hashCode() + Double.hashCode(speed);
        }
    }
}
