// Crear un programa que determine e informe los primeros n números primos,
// comenzando de un número x. Se debe leer x y n.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a,b;
        int cont=0;
        System.out.println("Ingrese un número");
        a= scanner.nextInt();
        System.out.println("Ingrese una cantidad de números primos");
        b=scanner.nextInt();
        while(cont<b){
            int div=0;
            for(int i=1;i<=a;i++){
                if(a%i==0){
                    div++;
                }
            }
            if (div==2){
                System.out.println(a);
                cont++;
            }
            a++;
        }
    }
}