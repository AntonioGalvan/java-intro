package Bucles;

public class BuclesMain {
    public static void main(String[] args) {
        //for
        for (int i = 0; i <= 6; i += 2) {
            System.out.println("Iteration: " + i);
        }

        //while
        int counter = 0;

        int acumulador = 0;
        while (counter < 5) {
            System.out.println("counter: " + counter);
            counter++;
            acumulador += counter;
        }

        System.out.println("Acumulador: " + acumulador);

        int counter2 = 10;

        do {
            System.out.println("Entró al counter");
            counter2++;
        } while (counter2 < 5);
    }
}
