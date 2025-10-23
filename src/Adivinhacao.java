import java.util.Random;
import java.util.Scanner;

public class Adivinhacao {
    public static void main(String[] args) {
        Scanner numero = new Scanner(System.in);
        int randomNum = new Random().nextInt(50);
        int tentativas = 4;

        for (int i = 5; i <= 5; i--) {
            System.out.println("Digite um numero: ");
            int num = numero.nextInt();

            if (num == randomNum){
                System.out.println(String.format("Voce adivinhou, o numero era %d", randomNum));
                break;
            }

            if (num > randomNum) {
                System.out.println("O numero é menor");
            } else  {
                System.out.println("O numero é maior");
            }

            if (tentativas == 0) {
                System.out.println("Tentativas esgotadas");
                break;
            }
            System.out.println(String.format("Voce tem %d tentativas", tentativas));
            tentativas--;
        }
    }
}
