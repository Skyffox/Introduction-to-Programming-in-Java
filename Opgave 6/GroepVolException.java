/* Deze exceptie wordt gegooid als er niets meer bij een groep past. */
class GroepVolException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    GroepVolException() {
        super("Groep is vol!");
    }
}
