package ScannerExample02;

import java.util.Scanner;

public class ScannerMain {
    public static void main(String[] args) {
        //Creamos un objeto scanner para leer datos de entrada
        //Le pasamos System.in que representa la entrada estándar (teclado)
        // sc es el lector conectado al teclado
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un número entero: ");
        //nextInt() pausa la ejecución del programa y espera a que el usuario escriba
        //Convierte lo ingresado a int
        int a = sc.nextInt();

        System.out.println("Valor de a: " + a);

        //Cerramos el escanner para liberar el recurso
        sc.close();
    }
}
