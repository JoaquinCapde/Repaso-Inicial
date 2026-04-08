// Crear un programa que informe su peso efectivo en la luna,
// sabiendo que este será un 17% respecto a su peso en la tierra.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float a;
        System.out.println("Ingrese su peso (sin letras)");
        a=scanner.nextFloat();
        float pesoLunar = (a*17)/100;
        System.out.println("Su peso en la luna seria de "+pesoLunar+"kg");
    }
}