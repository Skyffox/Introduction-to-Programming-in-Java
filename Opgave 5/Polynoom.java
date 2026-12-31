/*
 * Polynoom.java:
 * In dit bestand staan alle methoden die van toepassing zijn op onze polynomen.
 * Een polynoom is een lijst van paren. Deze lijst is altijd vereenvoudigd: de
 * machten staan van hoog naar laag, elke macht komt een keer voor en termen met
 * coefficient nul zijn weggelaten.
 */

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class Polynoom implements PolynoomInterface {
    private final List<Paar> termen;

    /* Alle andere constructors komen hier uit, dus elke polynoom wordt vereenvoudigd. */
    Polynoom(List<Paar> termen) {
        this.termen = vereenvoudig(termen);
    }

    /* Leest een polynoom in uit een bestand. */
    Polynoom(File bestand) {
        this(leesTermen(bestand));
    }

    /*
     * Maakt een polynoom van losse getallen, om en om een coefficient en een macht.
     * Dus new Polynoom(4, 8, 3, 0) is 4 x^8 + 3. Zonder getallen is de polynoom 0.
     */
    Polynoom(double... lijst) {
        this(maakTermen(lijst));
    }

    private static List<Paar> maakTermen(double... lijst) {
        if (lijst.length % 2 != 0) {
            throw new IllegalArgumentException("Elke coefficient heeft een macht nodig.");
        }

        List<Paar> termen = new ArrayList<>();
        for (int i = 0; i < lijst.length; i += 2) {
            termen.add(new Paar(lijst[i], (int) lijst[i + 1]));
        }
        return termen;
    }

    /*
     * Op elke regel van het bestand staat een term: eerst de coefficient en dan,
     * na een komma, de macht. Lege regels worden overgeslagen.
     */
    private static List<Paar> leesTermen(File bestand) {
        List<Paar> termen = new ArrayList<>();

        try (Scanner input = new Scanner(bestand)) {
            while (input.hasNextLine()) {
                String regel = input.nextLine().trim();
                if (!regel.isEmpty()) {
                    termen.add(leesTerm(regel));
                }
            }
        } catch (IOException error) {
            throw new IllegalArgumentException("Het bestand " + bestand + " kan niet gelezen worden.", error);
        }
        return termen;
    }

    private static Paar leesTerm(String regel) {
        String[] delen = regel.split(",");
        if (delen.length != 2) {
            throw new IllegalArgumentException("Ongeldige term: " + regel);
        }

        try {
            return new Paar(Double.parseDouble(delen[0].trim()), Integer.parseInt(delen[1].trim()));
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Ongeldige term: " + regel, error);
        }
    }

    /*
     * De termen worden eerst gesorteerd op macht. Daarna staan termen met dezelfde
     * macht naast elkaar, zodat hun coefficienten opgeteld kunnen worden. Het
     * resultaat is een nieuwe lijst.
     */
    private static List<Paar> vereenvoudig(List<Paar> termen) {
        List<Paar> gesorteerd = new ArrayList<>(termen);
        Collections.sort(gesorteerd);

        List<Paar> resultaat = new ArrayList<>();
        int i = 0;
        while (i < gesorteerd.size()) {
            int macht = gesorteerd.get(i).getMacht();
            double coefficient = 0;

            /* Tel alle termen met deze macht op, i komt uit bij de volgende macht. */
            while (i < gesorteerd.size() && gesorteerd.get(i).getMacht() == macht) {
                coefficient += gesorteerd.get(i).getCoeff();
                i++;
            }
            if (coefficient != 0) {
                resultaat.add(new Paar(coefficient, macht));
            }
        }
        return resultaat;
    }

    /* De constructor telt de termen met dezelfde macht bij elkaar op. */
    @Override
    public Polynoom telop(Polynoom ander) {
        List<Paar> som = new ArrayList<>(termen);
        som.addAll(ander.termen);
        return new Polynoom(som);
    }

    /* Trekt de andere polynoom van deze polynoom af. */
    @Override
    public Polynoom trekaf(Polynoom ander) {
        List<Paar> verschil = new ArrayList<>(termen);
        for (Paar paar : ander.termen) {
            verschil.add(new Paar(-paar.getCoeff(), paar.getMacht()));
        }
        return new Polynoom(verschil);
    }

    /*
     * Vermenigvuldigt elke term met elke term van de andere polynoom. De
     * coefficienten worden vermenigvuldigd en de machten opgeteld.
     */
    @Override
    public Polynoom vermenigvuldig(Polynoom ander) {
        List<Paar> product = new ArrayList<>();
        for (Paar paar1 : termen) {
            for (Paar paar2 : ander.termen) {
                product.add(new Paar(paar1.getCoeff() * paar2.getCoeff(),
                    paar1.getMacht() + paar2.getMacht()));
            }
        }
        return new Polynoom(product);
    }

    /* De afgeleide van a x^n is (a * n) x^(n - 1), een constante valt weg. */
    @Override
    public Polynoom differentieer() {
        List<Paar> afgeleide = new ArrayList<>();
        for (Paar paar : termen) {
            if (paar.getMacht() != 0) {
                afgeleide.add(new Paar(paar.getCoeff() * paar.getMacht(), paar.getMacht() - 1));
            }
        }
        return new Polynoom(afgeleide);
    }

    /*
     * De primitieve van a x^n is (a / (n + 1)) x^(n + 1). De constante die je
     * overhoudt bij het primitiveren is hier altijd 1.
     */
    @Override
    public Polynoom integreer() {
        List<Paar> primitieve = new ArrayList<>();
        for (Paar paar : termen) {
            int macht = paar.getMacht() + 1;
            if (macht == 0) {
                throw new IllegalArgumentException("De primitieve van x^-1 is geen polynoom.");
            }
            primitieve.add(new Paar(paar.getCoeff() / macht, macht));
        }
        primitieve.add(new Paar(1, 0));
        return new Polynoom(primitieve);
    }

    @Override
    public boolean equals(Polynoom ander) {
        return ander != null && termen.equals(ander.termen);
    }

    /* Deze equals wordt gebruikt door JUnit en de Java collecties. */
    @Override
    public boolean equals(Object object) {
        return object instanceof Polynoom && equals((Polynoom) object);
    }

    @Override
    public int hashCode() {
        return termen.hashCode();
    }

    /*
     * Zet een plus of een min tussen de termen. Het minteken van een term wordt het
     * teken ertussen, daarom wordt de term zelf zonder minteken geprint. Alleen de
     * eerste term houdt zijn eigen minteken.
     */
    @Override
    public String toString() {
        if (termen.isEmpty()) {
            return "0";
        }

        StringBuilder tekst = new StringBuilder(termen.get(0).toString());
        for (Paar paar : termen.subList(1, termen.size())) {
            tekst.append(paar.getCoeff() < 0 ? " - " : " + ");
            tekst.append(new Paar(Math.abs(paar.getCoeff()), paar.getMacht()));
        }
        return tekst.toString();
    }
}
