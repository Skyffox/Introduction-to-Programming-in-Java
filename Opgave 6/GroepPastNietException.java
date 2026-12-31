/* Deze exceptie wordt gegooid als er geen geschikte kamer is voor een groep. */
class GroepPastNietException extends Exception {
    private static final long serialVersionUID = 1L;

    GroepPastNietException() {
        super("Deze groep past helaas niet in het hotel.");
    }
}
