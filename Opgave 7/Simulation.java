/*
 * Simulation.java:
 * Deze klasse start de verkeerssimulatie en tekent de kaart met de rijdende
 * voertuigen in een venster. Als alle voertuigen op hun bestemming zijn, sluit
 * het venster en worden de statistieken geprint.
 */

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.io.File;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class Simulation extends JPanel {
    private static final long serialVersionUID = 1L;

    /* Met deze optie draait de simulatie zonder venster, zo snel als het kan. */
    private static final String ZONDER_VENSTER = "--zonder-venster";

    /* De breedte en hoogte in pixels van het venster waarin we tekenen. */
    private static final int GROOTTE = 800;

    /*
     * Het aantal meter dat er in elke pixel gaat. We maken het scherm in totaal
     * tien kilometer breed.
     */
    private static final double METERS_PER_PIXEL = 10000.0 / GROOTTE;

    /*
     * Dit is het aantal frames per seconde waarmee getekend wordt. De simulatie
     * gaat zoveel keer sneller dan de werkelijkheid als de speedup factor.
     */
    private static final double FRAMES_PER_SECOND = 60.0;
    private static final double SPEEDUP_FACTOR = 20.0;

    private final transient Verkeer verkeer;

    /* Het aantal frames dat het verkeer al heeft gereden. */
    private long gezetteFrames = 0;

    Simulation(Verkeer verkeer) {
        this.verkeer = verkeer;
        setPreferredSize(new Dimension(GROOTTE, GROOTTE));
        setBackground(Color.WHITE);
    }

    public static void main(String[] args) {
        boolean zonderVenster = args.length == 2 && args[0].equals(ZONDER_VENSTER);
        if (args.length != 1 && !zonderVenster) {
            System.out.println("Gebruik: java Simulation [" + ZONDER_VENSTER + "] <kaart>");
            System.exit(1);
        }

        try {
            Verkeer verkeer = new Verkeer(new File(args[args.length - 1]));
            if (zonderVenster) {
                simuleer(verkeer);
            } else {
                SwingUtilities.invokeLater(() -> openVenster(verkeer));
            }
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("De kaart kan niet gelezen worden: " + e.getMessage());
            System.exit(1);
        }
    }

    /* Laat het verkeer rijden zonder iets te tekenen. */
    private static void simuleer(Verkeer verkeer) {
        while (!verkeer.isKlaar()) {
            verkeer.step();
        }
        System.out.println(verkeer.getStatistieken());
    }

    private static void openVenster(Verkeer verkeer) {
        JFrame frame = new JFrame("Inleiding Programmeren Verkeerssimulatie");
        Simulation simulation = new Simulation(verkeer);

        frame.add(simulation);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);
        simulation.start(frame);
    }

    /*
     * De timer laat het verkeer rijden totdat alle voertuigen zijn aangekomen. Een
     * timer is niet precies, daarom kijken we hoeveel frames er volgens de klok
     * gezet hadden moeten zijn en halen we de gemiste frames in.
     */
    private void start(JFrame frame) {
        long begin = System.nanoTime();
        Timer timer = new Timer((int) (1000.0 / FRAMES_PER_SECOND), null);
        timer.addActionListener(e -> {
            double seconden = (System.nanoTime() - begin) / 1e9;
            while (gezetteFrames < seconden * FRAMES_PER_SECOND && !verkeer.isKlaar()) {
                verkeer.step();
                gezetteFrames++;
            }
            repaint();

            if (verkeer.isKlaar()) {
                timer.stop();
                System.out.println(verkeer.getStatistieken());
                frame.dispose();
            }
        });
        timer.start();
    }

    /* Tekent de wegen, de vertices en de voertuigen. (X,Y) = (0,0) zit linksboven! */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.RED);
        for (Graph.Edge edge : verkeer.getGraph().getEdges()) {
            g2.draw(edge.asLine());
        }

        g2.setColor(Color.BLUE);
        for (Graph.Vertex vertex : verkeer.getGraph().getVertices()) {
            g2.fill(vertex.asRect());
        }

        g2.setColor(Color.BLACK);
        for (Vehicle voertuig : verkeer.getOnderweg()) {
            g2.fill(voertuig.asEllipse());
        }

        /* Zorgt op sommige systemen (zoals Linux) voor een vloeiend beeld. */
        Toolkit.getDefaultToolkit().sync();
    }

    /* Zet een snelheid in meter per seconde om naar pixels per frame. */
    static double speedToPixels(double speed) {
        return (speed * SPEEDUP_FACTOR) / (FRAMES_PER_SECOND * METERS_PER_PIXEL);
    }

    /* Zet een aantal frames om naar het aantal gesimuleerde seconden. */
    static double framesToSeconds(double frames) {
        return frames * SPEEDUP_FACTOR / FRAMES_PER_SECOND;
    }

    static double pixelsToMeters(double pixels) {
        return pixels * METERS_PER_PIXEL;
    }
}
