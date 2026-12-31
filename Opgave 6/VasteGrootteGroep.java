/*
 * VasteGrootteGroep.java:
 * Deze klasse kan alles wat de groep klasse kan maar vergroot nooit de innerlijke
 * array. De groep behoudt altijd de grootte waar hij mee begon.
 */

class VasteGrootteGroep<T> extends Groep<T> {
    VasteGrootteGroep(int grootte) {
        super(grootte);
    }

    @Override
    public void add(T nieuw) {
        if (isVol()) {
            throw new GroepVolException();
        }
        super.add(nieuw);
    }
}
