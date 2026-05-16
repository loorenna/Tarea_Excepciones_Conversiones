public class EdadInvalidaException extends Exception {

    private int edadIngresada;

    public EdadInvalidaException(int edadIngresada) {

        super("Edad inválida: " + edadIngresada +
                ". La edad debe estar entre 0 y 120.");

        this.edadIngresada = edadIngresada;
    }

    public int getEdadIngresada() {
        return edadIngresada;
    }
}