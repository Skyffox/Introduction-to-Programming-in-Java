/*
 * Kamer.java:
 * Om iedereen een slaapplaats te bieden moeten er kamers aangemaakt worden. Er
 * zijn drie soorten kamers: een eenpersoonskamer, een tweepersoonskamer en een
 * vierpersoonskamer. In een kamer kunnen gasten worden gezet, die er later ook
 * weer uit kunnen.
 */

abstract class Kamer implements KamerInterface {
    private final VasteGrootteGroep<Gast> gasten;

    Kamer(int kamerGrootte) {
        gasten = new VasteGrootteGroep<>(kamerGrootte);
    }

    @Override
    public VasteGrootteGroep<Gast> getGasten() {
        return gasten;
    }

    /* Geeft het aantal gasten dat maximaal in de kamer past. */
    public int getKamerGrootte() {
        return gasten.getCapaciteit();
    }

    public boolean kamerLeeg() {
        return gasten.isLeeg();
    }

    public void zetUitKamer() {
        gasten.maakLeeg();
    }

    /* Zet een hele groep in de kamer. Dit kan alleen als de kamer leeg en groot genoeg is. */
    public void zetInKamer(Groep<Gast> groep) throws KamerAlBezetException, KamerTeKleinException {
        if (!kamerLeeg()) {
            throw new KamerAlBezetException();
        }
        if (getKamerGrootte() < groep.getAantal()) {
            throw new KamerTeKleinException();
        }
        for (Gast gast : groep) {
            gasten.add(gast);
        }
    }
}
