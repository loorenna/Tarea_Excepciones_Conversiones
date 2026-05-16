public class ConversorMonedas {

    // Método con throws
    public static double convertir(String origen,
                                   String destino,
                                   double cantidad)
            throws MonedaNoSoportadaException {

        double tasa;

        // Validar monedas soportadas
        if (origen.equals("USD") && destino.equals("EUR")) {

            tasa = 0.92;

        } else if (origen.equals("EUR") && destino.equals("USD")) {

            tasa = 1.09;

        } else {

            // throw manual
            throw new MonedaNoSoportadaException(origen + " o " + destino);
        }

        return cantidad * tasa;
    }
}