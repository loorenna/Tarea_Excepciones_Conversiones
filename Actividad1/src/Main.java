import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            // Solicitar número al usuario
            System.out.print("Ingrese un número entero: ");
            String entrada = scanner.nextLine();

            // Convertir String a int
            int numero = Integer.parseInt(entrada);

            // División
            double resultado = 100 / numero;

            System.out.println("Resultado: " + resultado);

        } catch (ArithmeticException e) {

            // Error división por cero
            System.out.println("No se puede dividir por cero.");

        } catch (NumberFormatException e) {

            // Error si no es número
            System.out.println("Debe ingresar un número válido.");

        } finally {

            // Siempre se ejecuta
            System.out.println("Programa finalizado correctamente.");
        }

        scanner.close();
    }
}