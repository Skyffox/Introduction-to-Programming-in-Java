/* Deze exceptie wordt gegooid als een groep te groot is voor een kamer. */
class KamerTeKleinException extends Exception {
    private static final long serialVersionUID = 1L;

    KamerTeKleinException() {
        super("Deze kamer is te klein.");
    }
}
