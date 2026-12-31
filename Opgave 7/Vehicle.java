/*
 * Vehicle.java:
 * Een voertuig rijdt over de wegen van de graaf naar zijn bestemming. Bij elke
 * vertex kiest het voertuig de volgende weg van de snelste route.
 */

import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;

class Vehicle implements VehicleInterface {
    private final Graph.Vertex bestemming;

    /* De laatste vertex waar het voertuig is geweest. */
    private Graph.Vertex vorige;

    /* De weg waar het voertuig nu op rijdt, null als er geen weg (meer) is. */
    private Graph.Edge weg;

    /* Het aantal pixels dat op de huidige weg is afgelegd. */
    private double afgelegd = 0;

    /* Voor de statistieken: de afstand in pixels, de tijd in frames en de gereden wegen. */
    private double totaleAfstand = 0;
    private double reistijd = 0;
    private int aantalWegen = 0;

    Vehicle(Graph.Vertex oorsprong, Graph.Vertex bestemming) {
        this.bestemming = bestemming;
        vorige = oorsprong;
        weg = oorsprong.getNextEdge(bestemming);
    }

    /*
     * Beweegt het voertuig een frame vooruit. Als het einde van de weg wordt
     * bereikt, rijdt het voertuig in de rest van het frame door op de volgende weg.
     */
    @Override
    public void step() {
        /* Het deel van dit frame dat nog over is, van 1 (alles) tot 0 (niets). */
        double restFrame = 1;

        while (weg != null && restFrame > 0) {
            double pixelsPerFrame = Simulation.speedToPixels(weg.getMaxSpeed());
            double restWeg = weg.getLength() - afgelegd;

            if (pixelsPerFrame * restFrame < restWeg) {
                /* Het einde van de weg wordt in dit frame niet gehaald. */
                afgelegd += pixelsPerFrame * restFrame;
                reistijd += restFrame;
                restFrame = 0;
            } else {
                /* Rijd de weg uit, dat kost restWeg / pixelsPerFrame van het frame. */
                reistijd += restWeg / pixelsPerFrame;
                restFrame -= restWeg / pixelsPerFrame;
                neemVolgendeWeg();
            }
        }
    }

    /* Zet het voertuig op het einde van de huidige weg en zoekt de volgende weg op. */
    private void neemVolgendeWeg() {
        totaleAfstand += weg.getLength();
        aantalWegen++;
        afgelegd = 0;
        vorige = weg.other(vorige);
        weg = vorige.getNextEdge(bestemming);
    }

    @Override
    public boolean reachedDestination() {
        return vorige.equals(bestemming);
    }

    /* Geeft aan of het voertuig zijn bestemming kan bereiken. */
    public boolean heeftRoute() {
        return reachedDestination() || weg != null;
    }

    @Override
    public Graph.Vertex getDestination() {
        return bestemming;
    }

    /* De tijd in frames die het voertuig onderweg is geweest. */
    public double getReistijd() {
        return reistijd;
    }

    /* De afstand in pixels van alle wegen die helemaal zijn afgelegd. */
    public double getTotaleAfstand() {
        return totaleAfstand;
    }

    /* Het aantal kruispunten tussen de oorsprong en de huidige weg. */
    public int getAantalKruispunten() {
        return Math.max(0, aantalWegen - 1);
    }

    @Override
    public Ellipse2D asEllipse() {
        Point2D punt = asPoint();
        return new Ellipse2D.Double(punt.getX() - 5, punt.getY() - 5, 10, 10);
    }

    /* De positie ligt op de lijn tussen de vorige en de volgende vertex. */
    @Override
    public Point2D asPoint() {
        Point2D begin = vorige.asPoint();
        if (weg == null || weg.getLength() == 0) {
            return begin;
        }

        Point2D eind = weg.other(vorige).asPoint();
        double deel = afgelegd / weg.getLength();
        return new Point2D.Double(
            begin.getX() + deel * (eind.getX() - begin.getX()),
            begin.getY() + deel * (eind.getY() - begin.getY()));
    }
}
