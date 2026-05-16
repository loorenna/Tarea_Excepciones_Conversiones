public class Main {

    public static void main(String[] args) {

        try {

            Estudiante e1 = new Estudiante("Ana", 20, 9.5);
            e1.mostrarInformacion();

            Estudiante e2 = new Estudiante("Carlos", 18, 8.7);
            e2.mostrarInformacion();

            // Edad inválida
            Estudiante e3 = new Estudiante("Luis", -5, 7.0);
            e3.mostrarInformacion();

        } catch (EdadInvalidaException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}