/* Deze exceptie wordt gegooid als er al gasten in een kamer zitten. */
class KamerAlBezetException extends Exception {
    private static final long serialVersionUID = 1L;

    KamerAlBezetException() {
        super("Deze kamer is al bezet.");
    }
}
