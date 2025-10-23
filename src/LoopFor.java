import java.util.Scanner;

public class LoopFor {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int soma = 0;
        for (int i = 0; i < 5; i++) {
            System.out.println("Digite um numero:");
            soma += leitura.nextInt();

        }
        System.out.println(String.format("A soma dos numeros sao: %d", soma));
    }
}