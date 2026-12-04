public class SalaPlena extends Exception {

    /**
     * Excepcio que es genera quan la sala esta plena.
     */
    public SalaPlena() {
        super("No es pot afegir el pacient. La sala esta plena.");
    }
}