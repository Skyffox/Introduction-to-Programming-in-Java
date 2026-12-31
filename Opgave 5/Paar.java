/*
 * Paar.java:
 * Een paar is een term van een polynoom, in andere woorden, een coefficient en
 * een macht. Hier staat ook hoe een term geprint moet worden.
 */

class Paar implements Comparable<Paar> {
    private final double coefficient;
    private final int macht;

    Paar(double coefficient, int macht) {
        this.coefficient = coefficient;
        this.macht = macht;
    }

    public int getMacht() {
        return macht;
    }

    public double getCoeff() {
        return coefficient;
    }

    /* Sorteert paren van de hoogste naar de laagste macht. */
    @Override
    public int compareTo(Paar ander) {
        return Integer.compare(ander.macht, macht);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Paar)) {
            return false;
        }
        Paar ander = (Paar) object;
        return Double.compare(coefficient, ander.coefficient) == 0 && macht == ander.macht;
    }

    @Override
    public int hashCode() {
        return 31 * Double.hashCode(coefficient) + macht;
    }

    /*
     * Geeft bijvoorbeeld "3.0 x^2", "x" of "5.0". Een coefficient van 1 of -1 wordt
     * niet geprint, behalve als er geen x is.
     */
    @Override
    public String toString() {
        if (macht == 0) {
            return String.valueOf(coefficient);
        }

        String variabele = macht == 1 ? "x" : "x^" + macht;
        if (coefficient == 1) {
            return variabele;
        }
        if (coefficient == -1) {
            return "-" + variabele;
        }
        return coefficient + " " + variabele;
    }
}
