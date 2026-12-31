/*
 * Groep.java:
 * Een groep is een verzameling objecten van een bepaald type. Deze klasse
 * gebruikt een array die in grootte verdubbeld wordt op het moment dat hij vol
 * zit. Een groep kan bijvoorbeeld bestaan uit gasten die komen inchecken of die
 * al ingecheckt zijn. Doordat de Iterable interface wordt toegepast kunnen er ook
 * for each loops worden gebruikt.
 */

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class Groep<T> implements Iterable<T>, GroepInterface<T> {
    private Object[] groep;

    /* De elementen staan altijd vooraan, op plek 0 tot en met aantal - 1. */
    private int aantal = 0;

    /* Deze constructor neemt een initiele grootte voor de objecten array. */
    Groep(int grootte) {
        groep = new Object[grootte];
    }

    Groep() {
        this(1);
    }

    /* Voegt een element toe en verdubbelt eerst de array als deze vol zit. */
    @Override
    public void add(T nieuw) {
        if (isVol()) {
            groep = Arrays.copyOf(groep, Math.max(1, groep.length * 2));
        }
        groep[aantal++] = nieuw;
    }

    /*
     * Geeft het element op een plek in de array, of null als die plek leeg is.
     * SuppressWarnings staat hier omdat er een onveilige cast wordt gemaakt. Dit
     * gaat altijd goed, omdat add alleen objecten van type T toelaat.
     */
    @Override
    @SuppressWarnings("unchecked")
    public T get(int i) {
        return (T) groep[i];
    }

    /* Deze methode returnt de grootte van de huidige array. */
    @Override
    public int getCapaciteit() {
        return groep.length;
    }

    /* Deze methode returnt het aantal elementen dat in de groep zit. */
    public int getAantal() {
        return aantal;
    }

    @Override
    public boolean isLeeg() {
        return aantal == 0;
    }

    public boolean isVol() {
        return aantal == groep.length;
    }

    @Override
    public void maakLeeg() {
        groep = new Object[groep.length];
        aantal = 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new GroepIterator();
    }

    /* Loopt alle elementen af, de lege plekken in de array worden overgeslagen. */
    private class GroepIterator implements Iterator<T> {
        private int teller = 0;

        @Override
        public boolean hasNext() {
            return teller < aantal;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return get(teller++);
        }
    }
}
