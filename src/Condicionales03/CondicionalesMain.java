package Condicionales03;

public class CondicionalesMain {
    public static void main(String[] args) {
        int age = 19;

        boolean isAdult = age > 17;

        if (isAdult) {
            System.out.println("Eres mayor de edad");
        } else {
            System.out.println("Eres menor de edad");
        }

        //Switch
        int day = 3;

        //A diferencia de C# si no cerramos un case con break sigue ejecutando el siguiente case
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
                break;
        }
    }
}
