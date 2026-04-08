//  Crear un programa que pida al usuario escoger entre dos opciones:
//  a. Ingresar peso en libras y altura en pulgadas
//  b. Ingresar peso en kilogramos y altura en metros
//  Una vez seleccionada la opción, pedir al usuario que ingrese peso y
//  altura, y según esos datos calcular el índice de masa corporal. Si el
//  índice de masa corporal es menor a 18.5 se debe informar “bajo peso”, si esta
//  entre 18.5 y 24.9 se debe informar “normal”, si esta entre 25 y 29.9 se debe informar
//  “sobrepeso”, y si es mayor a 30 se debe informar “obeso”. Para calcular la masa corporal
//  se debe hacer:
//  ∙ masaCorporal = (pesoEnLibras x 703)/(alturaEnPulgadas x alturaEnPulgadas) ó
//  ∙ masaCorporal = pesoEnKilogramos/(alturaEnMetros x alturaEnMetros)
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        float peso;
        float altura;
        float imc=0;
        do{
            System.out.println("Elija una opcion:");
            System.out.println("[1] - Ingresar peso en libras y altura en pulgadas");
            System.out.println("[2] - Ingresar peso en kilogramos y altura en metros");
            opcion=scanner.nextInt();
            System.out.println("Ingresar peso");
            peso=scanner.nextFloat();
            System.out.println("Ingresar altura");
            altura=scanner.nextFloat();
            switch (opcion) {
                case 1:
                    imc=(peso*703)/(altura*altura);
                    break;
                case 2:
                    imc=peso/(altura*altura);
                    break;
                default:
                    System.out.println("No es opcion");
                    break;
            }
            if (imc<18.5){
                System.out.println("Bajo peso");
            }
            if (imc>18.5 && imc<24.9) {
                System.out.println("Normal");
            }
            if (imc>25 && imc<29.9){
                System.out.println("Sobrepeso");
            }
            if (imc>30) {
                System.out.println("OBESA");
            }
        } while (opcion==1 || opcion==2);

    }
}