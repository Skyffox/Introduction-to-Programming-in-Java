import java.util.Collection;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;

interface GraphInterface {
    /*
     * Voegt een vertex toe aan een graaf. Maakt van het x en y coordinaat eerst
     * een nieuwe vertex. Chain deze naar de methode eronder!
     *
     * @param name De naam van de nieuwe vertex.
     * @param x,y De locatie van de nieuwe vertex.
     */
    void addVertex(String name, double x, double y);
    void addVertex(String name, Graph.Vertex vertex);

    /*
     * Voeg een nieuwe kant toe aan de graaf. Neemt de namen van twee vertices
     * of twee referenties naar vertices en maakt een kant met de gegeven
     * maximumsnelheid. Chain deze wederom naar de methode eronder.
     *
     * @param name1,name2 De namen van de vertices die je wilt verbinden.
     * @param speed De maximumsnelheid op deze weg/kant.
     */
    void addEdge(String name1, String name2, double speed);
    void addEdge(Graph.Vertex origin, Graph.Vertex destination, double speed);

    /*
     * Returnt de vertex met een bepaalde naam
     *
     * @param name De naam van de gewenste vertex.
     * @return De vertex die de gevraagde naam draagt.
     */
    Graph.Vertex getVertex(String name);

    /*
     * Simpele setters voor de vertices en kanten van de graaf. Vergeet niet dat
     * klassen zoals ArrayLists ook Collections zijn dus schrik daar niet van.
     *
     * @return Een lijst met dan wel edges of vertices van de graaf.
     * @see https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html#values--
     */
    Collection<Graph.Vertex> getVertices();
    Collection<Graph.Edge> getEdges();
}

interface VertexInterface {
    /*
     * Voeg een kant toe aan een vertex. Let erop dat je controleert of de
     * kant niet al in de vertex zit!
     *
     * @param edge Een kant om toe te voegen.
     * @see https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html#contains-java.lang.Object-
     */
    void addEdge(Graph.Edge edge);

    /*
     * Bereken de euclidische afstand van deze vertex naar een andere.
     *
     * @param that Een andere vertex.
     * @return De euclidische afstand tussen this en that.
     * @see https://docs.oracle.com/javase/8/docs/api/java/awt/geom/Point2D.html#distance-java.awt.geom.Point2D-
     */
    double distance(Graph.Vertex that);

    /*
     * Gegeven een eindbestemming, zoek op in de routing tabellen naar welke
     * kant we een voertuig moeten sturen. Als routing tabellen nog niet
     * aangemaakt zijn mag je een willekeurige uitgaande kant returnen.
     *
     * @param destination De eindbestemming van een voertijd.
     * @return Een van de uitgaande kanten van deze vertex.
     */
    Graph.Edge getNextEdge(Graph.Vertex destination);

    /*
     * Geven een vertex weer als een vierkant dan wel een punt in de ruimte.
     *
     * @return Een Rectangle2D of Point2D op de positie van deze vertex.
     * @see https://docs.oracle.com/javase/8/docs/api/java/awt/geom/Rectangle2D.html
     * @see https://docs.oracle.com/javase/8/docs/api/java/awt/geom/Point2D.html
     */
    Rectangle2D asRect();
    Point2D asPoint();
}

interface EdgeInterface {
    /*
     * Return de euclidische lengte van een kant.
     *
     * @return De euclidische lengte van een kant.
     * @link Vertex.distance
     */
    double getLength();

    /*
     * Een getter voor de maximumsnelheid op een weg (kant).
     *
     * @return De maximumsnelheid van deze kant.
     */
    double getMaxSpeed();

    /*
     * Geeft, voor het algoritme van Dijkstra, het totale gewicht van de weg
     * terug. Dat wil effectief zeggen de tijd die je bezig bent om van de ene
     * naar de andere kant te komen.
     *
     * @return Het totale gewicht van deze kant.
     * @link getLength
     * @link getMaxSpeed
     */
    double getWeight();

    /*
     * Geeft een kant weer als een lijn tussen twee punten.
     *
     * @return Een Line2D tussen de twee vertices van deze kant.
     * @link Vertex.asPoint
     * @see https://docs.oracle.com/javase/8/docs/api/java/awt/geom/Line2D.html
     */
    Line2D asLine();

    /*
     * Returnt de andere vertex in een kant.
     *
     * @param one Een vertex aan de ene kant van de kant.
     * @return De vertex aan de andere kant van de kant of null als one niet
     * in de kant zit.
     */
    Graph.Vertex other(Graph.Vertex one);

    /*
     * Controleert of de gegeven vertex een van de twee vertices van de kant is.
     *
     * @param vertex De vertex waarvan je wilt controleren of deze kant hem
     * bevat.
     * @return true als de kant vertex bevat, anders false.
     */
    boolean contains(Graph.Vertex vertex);

    /*
     * Controleer of twee kanten hetzelfde zijn. Bedenk je wat er gebeurt als je
     * een vertrex A->B vergelijkt met een vertex B->A!
     */
    boolean equals(Object other);
}

interface VehicleInterface {
    /*
     * Beweeg het voertuig met een bepaalde afstand naar voren en doe eventueel
     * nog wat nodige administratie.
     */
    void step();

    /*
     * Geef aan of het voertuig bij zijn bestemming is.
     *
     * @return true als het voertuig op zijn bestemming is, anders false.
     */
    boolean reachedDestination();

    /*
     * Simpele getter voor de eindbestemming van het voertuig.
     *
     * @return De eindbestemming van het voertuig.
     */
    Graph.Vertex getDestination();

    /*
     * Geven een voertuig weer als een cirkeltje of een punt.
     *
     * @return Een Ellipse2D of Point2D op de positie van deze vertex.
     * @see https://docs.oracle.com/javase/8/docs/api/java/awt/geom/Ellipse2D.html
     * @link Vertex.asPoint
     */
    Ellipse2D asEllipse();
    Point2D asPoint();
}
