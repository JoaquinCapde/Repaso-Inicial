// Crear un programa que pida al usuario ingresar un valor en pesos,
// e informe la cantidad mínima de billetes y monedas necesarias para
// la cantidad ingresada.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a;
        System.out.println("Ingrese un valor en pesos");
        a=scanner.nextInt();
        int mil=0;
        int cien=0;
        int diez=0;
        System.out.println("Se necesitan:");
        if (a>=1000) {
            while (a >= 1000) {
                a = a - 1000;
                mil++;
            }
            System.out.println(mil + " billetes de 1000");
        }
        if (a>=100){
            while (a>=100){
                a=a-100;
                cien++;
            }
            System.out.println(cien+" billetes de 100");
        }
        if (a>=10){
            while (a>=10){
                a=a-10;
                diez++;
            }
            System.out.println(diez+" billetes de 10");
        }
        System.out.println(a+" monedas");
    }
}