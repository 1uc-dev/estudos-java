import java.util.Random;
import java.util.Scanner;

public class LoopWhile {
    public static void main(String[] args) {
        Scanner numero = new Scanner(System.in);
        int num = 0;
        int soma = 0;
        while(num != -1) {
            System.out.println("Digite um numero ou -1 para sair");
            num = numero.nextInt();
            if (num != -1) {
                soma += num;
            }
        }
        System.out.println(String.format("A soma é: %d", soma));
    }
}
