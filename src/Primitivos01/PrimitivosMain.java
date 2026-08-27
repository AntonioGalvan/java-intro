package Primitivos01;

public class PrimitivosMain {
    public static void main(String[] args) {
        //Variables y constantes
        //Primitivos ===============================
        byte age = 26;
        short year = 2026;
        float price = 100.43F;
        double temperature = 23.8;
        long start = System.currentTimeMillis();
        long end = 9234234234234231L;
        char grade = 'A';
        boolean isActive = true;
        int x, y;

        x = 19;
        y = 34;

        System.out.println("Age: " + age);
        System.out.println("Year: " + year);
        System.out.println("Price: " + price);
        System.out.println("Temperature: " + temperature);
        System.out.println("Start: " + start);
        System.out.println("End: " + end);
        System.out.println("Grade: " + grade);
        System.out.println("isActive: " + isActive);
        System.out.println("x: " + x);
        System.out.println("y: " + y);

        final double TAX_RATE = 0.1;
        //TAX_RATE = 2;

        System.out.println("TAX_RATE: " + TAX_RATE);

        //Wrappers

        int edad = 25;

        String textoEdad = Integer.toString(edad);

        System.out.println("Edad: " + textoEdad);

    }
}
