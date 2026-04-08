// Crear un programa que pida al usuario tres números enteros y muestre
// la suma promedio, producto, menor y mayor de esos números.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese 3 numeros");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int suma = a+b+c;
        float prom = (a+b+c)/3;
        int prod = a*b*c;
        int ant=0;
        int may=0;
        int men=0;
        System.out.println("La summa es: "+suma);
        System.out.println("El promedio es: "+prom);
        System.out.println("El producto es: "+prod);
        may=Math.max(a,Math.max(b,c));
        men=Math.min(a,Math.min(b,c));
        System.out.println("El n° mayor es: "+may);
        System.out.println("El n° menor es: "+men);
    }
}