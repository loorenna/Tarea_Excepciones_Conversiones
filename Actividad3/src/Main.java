public class Main {

    public static void main(String[] args) {

        // ==========================
        // PARTE A - WIDENING
        // ==========================

        System.out.println("=== CONVERSIÓN IMPLÍCITA ===");

        byte b = 10;
        short s = b;
        int i = s;
        long l = i;
        float f = l;
        double d = f;

        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);

        // ==========================
        // PARTE B - CASTING
        // ==========================

        System.out.println("=== CONVERSIÓN EXPLÍCITA ===");

        double numero = 45.89;

        float numeroFloat = (float) numero;
        int numeroInt = (int) numero;
        short numeroShort = (short) numero;
        byte numeroByte = (byte) numero;

        System.out.println("double original: " + numero);
        System.out.println("float: " + numeroFloat);
        System.out.println("int: " + numeroInt);
        System.out.println("short: " + numeroShort);
        System.out.println("byte: " + numeroByte);

        // Se pierde la parte decimal al convertir a int, short y byte

        // ==========================
        // PARTE C - STRINGS
        // ==========================

        System.out.println("=== CONVERSIÓN CON STRINGS ===");

        String textoEntero = "2024";
        String textoDecimal = "98.6";
        String textoBoolean = "false";

        int entero = Integer.parseInt(textoEntero);
        double decimal = Double.parseDouble(textoDecimal);
        boolean booleano = Boolean.parseBoolean(textoBoolean);

        System.out.println("int: " + entero);
        System.out.println("double: " + decimal);
        System.out.println("boolean: " + booleano);

        // Convertir nuevamente a String

        String s1 = String.valueOf(entero);
        String s2 = Double.toString(decimal);
        String s3 = "" + booleano;

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        // ==========================
        // PARTE D - CASTING OBJETOS
        // ==========================

        System.out.println("=== CASTING DE OBJETOS ===");

        Animal animal = new Perro();

        if (animal instanceof Perro) {

            Perro perro = (Perro) animal;

            perro.ladrar();
        }
    }
}

class Animal {

    public void hacerSonido() {

        System.out.println("El animal hace un sonido.");
    }
}

class Perro extends Animal {

    public void ladrar() {

        System.out.println("El perro ladra.");
    }
}