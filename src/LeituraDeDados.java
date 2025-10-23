import java.util.Scanner;

public class LeituraDeDados {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = leitura.nextLine();
//        System.out.println(String.format("Ola %s", nome));

        if (nome.equalsIgnoreCase("Lucas")) {
            System.out.println(String.format("Seja bem-vindo %s", nome));
        } else {
            System.out.println("Voce nao é bem-vindo");
        }
    }
}
