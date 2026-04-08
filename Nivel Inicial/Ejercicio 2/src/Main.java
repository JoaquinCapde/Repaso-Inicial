// Crear un programa que informe si un número ingresado es par o impar.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el número");
        int a = scanner.nextInt();
        if ((a&2)==0){
            System.out.println("El número "+a+" es par");
        } else {
            System.out.println("El número "+a+" es impar");
        }
    }
}