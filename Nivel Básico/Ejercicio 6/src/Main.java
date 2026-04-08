// Crear un programa que pida al usuario un número entero de 5 dígitos, y que
// muestre por consola el resultado de la suma de todos sus dígitos. En el caso
// de que se ingrese un número de más dígitos o de menos dígitos informar el error
// y volver a pedir el número.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a;
        while (true) {
            System.out.println("Ingrese un numero entero de 5 digitos");
            a = scanner.nextInt();
            if (a >= 10000 && a <= 99999) {
                break;
            } else {
                System.out.println("ERROR");
            }
        }
        int suma = 0;
        while (a != 0) {
            suma += a % 10;
            a /= 10;
        }
        System.out.println("La suma de los digitos es: " + suma);
    }
}