// Crear un programa que adivine un número entre 1 y 1000 pensado por el usuario.
// El programa debe ir mostrando números y el usuario debe responder a cada número
// con un símbolo “>”, “<” o “=”, según el número pensado sea menor, mayor o igual
// que el mostrado por la computadora. Cuando se adivine el número se deberá mostrar
// un mensaje especificando cuantas preguntas ha necesitado para adivinar el número.
// No se debe realizar más de 10 preguntas, y se debe detectar si el usuario está haciendo
// trampa respondiendo con imposibles, como por ejemplo, es mayor que 4 y menor que 5.
import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int min=1;
        int max=1000;
        int cant=0;
        char signo;
        boolean respuesta=false;
        do {
            int numero = random.nextInt(max-min+1) + min;
            System.out.println("¿El numero que pensaste es: "+numero+"?");
            signo=scanner.next().charAt(0);
            if (signo=='<'){
                max=numero-1;
                cant++;
            } else if (signo=='>'){
                min=numero+1;
                cant++;
            } else if (signo=='='){
                respuesta=true;
                cant++;
                System.out.println("ADIVINE, la cantidad de intentos fueron "+cant);
            } else {
                System.out.println("Ingrese un signo >,< o =");
                cant++;
            }
            if (min>max) {
                System.out.println("ERROR");
                cant++;
                break;
            }
            if (cant==10){
                System.out.println("Perdiste, te quedaste sin intentos");
            }
        } while (!respuesta && cant<10);
    }
}