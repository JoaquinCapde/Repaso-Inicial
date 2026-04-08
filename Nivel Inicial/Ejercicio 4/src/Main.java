// Crear un programa que dado un carácter determine e
// informe si este es un dígito entre 0 y 9.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char a;
        System.out.println("Ingrese un caracter");
        a= scanner.next().charAt(0);
        if (a>='0' && a<='9'){
            System.out.println("Es un digito entre 0 y 9");
        } else {
            System.out.println("No es un digito entre 0 y 9");
        }
    }
}