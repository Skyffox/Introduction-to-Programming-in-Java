/*
 * Hotel.java:
 * Het hotel voegt alles samen. Een hotel heeft een willekeurige naam en een vast
 * aantal kamers, verdeeld over eenpersoonskamers, tweepersoonskamers en
 * vierpersoonskamers. Groepen gasten kunnen inchecken en uitchecken.
 */

import java.util.Random;

class Hotel implements HotelInterface {
    private static final int STANDAARD_GROOTTE = 10;

    /* De namen van steden waar het hotel kan staan. */
    private static final String[] NAAM_STEDEN = {
        "Budapest", "Bucharest", "Chisinau", "Tbilisi", "Munich", "Warsaw",
        "Cluj", "Moscow", "Zagreb", "Prague", "Ljubljana", "California"
    };

    /* De mogelijke namen van het hotel, op de plek van %s komt de stad. */
    private static final String[] NAAM_TEMPLATES = {
        "Grand %s Hotel", "Royal %s Hotel", "Hotel %s", "%s Hotel",
        "Hotel of %s"
    };

    private final String naam;
    private final VasteGrootteGroep<Kamer> kamers;

    /*
     * Een kwart van de kamers is een eenpersoonskamer, een kwart is een
     * vierpersoonskamer en de rest zijn tweepersoonskamers.
     */
    Hotel(int grootte) {
        Random random = new Random();
        String stad = NAAM_STEDEN[random.nextInt(NAAM_STEDEN.length)];
        naam = String.format(NAAM_TEMPLATES[random.nextInt(NAAM_TEMPLATES.length)], stad);

        kamers = new VasteGrootteGroep<>(grootte);
        int kwart = grootte / 4;

        for (int i = 0; i < kwart; i++) {
            kamers.add(new EenPersoonsKamer());
        }
        for (int i = 0; i < grootte - 2 * kwart; i++) {
            kamers.add(new TweePersoonsKamer());
        }
        for (int i = 0; i < kwart; i++) {
            kamers.add(new VierPersoonsKamer());
        }
    }

    @Override
    public String toString() {
        return naam;
    }

    @Override
    public int getAantalKamers() {
        return kamers.getAantal();
    }

    @Override
    public Kamer getKamer(int nummer) {
        return kamers.get(nummer);
    }

    /*
     * Maakt een hotel met het aantal kamers uit de argumenten van het programma.
     * Zonder argument krijgt het hotel de standaard grootte.
     */
    static Hotel vanArgumenten(String[] args) {
        if (args.length == 0) {
            return new Hotel(STANDAARD_GROOTTE);
        }

        int grootte = Integer.parseInt(args[0]);
        if (grootte < 1) {
            throw new IllegalArgumentException("Een hotel heeft minstens een kamer nodig.");
        }
        return new Hotel(grootte);
    }

    /*
     * Checkt een groep van willekeurige nieuwe gasten in. De gasten worden pas
     * aangemaakt als de groep in de grootste kamer past. Anders zou een veel te
     * groot aantal al het geheugen vullen.
     */
    public void checkIn(int aantalGasten) throws GroepPastNietException {
        int grootsteKamer = 0;
        for (Kamer kamer : kamers) {
            grootsteKamer = Math.max(grootsteKamer, kamer.getKamerGrootte());
        }
        if (aantalGasten > grootsteKamer) {
            throw new GroepPastNietException();
        }

        Groep<Gast> groep = new Groep<>();
        for (int i = 0; i < aantalGasten; i++) {
            groep.add(new Gast());
        }
        checkIn(groep);
    }

    /*
     * Probeert de groep in elke kamer te zetten, totdat het lukt. De kleinste
     * kamers staan vooraan, dus een groep krijgt altijd de kleinste geschikte kamer.
     */
    @Override
    public void checkIn(Groep<Gast> groep) throws GroepPastNietException {
        for (Kamer kamer : kamers) {
            try {
                kamer.zetInKamer(groep);
                return;
            } catch (KamerAlBezetException | KamerTeKleinException e) {
                /* Deze kamer is niet geschikt, probeer de volgende. */
                continue;
            }
        }
        throw new GroepPastNietException();
    }

    @Override
    public void checkUit(int kamernummer) {
        getKamer(kamernummer).zetUitKamer();
    }
}
