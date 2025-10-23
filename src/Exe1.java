import java.util.Scanner;

public class Exe1 {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

//        System.out.println("Digite um numero");
//        int n1 = n.nextInt();
//        System.out.println("Digite outro numero");
//        int n2 = n.nextInt();
//        if (n1 == n2) {
//            System.out.println("Sao iguais");
//            return;
//        } else if (n1 != n2) {
//            System.out.println("Sao diferentes");
//        }
//        if (n1 > n2) {
//            System.out.println(String.format("%d é maior que %d", n1, n2));
//        } else {
//            System.out.println(String.format("%d é menor que %d", n1, n2));
//        }


//        System.out.println("Digite 1 para calcular a area do quadrado ou 2 para area do circulo");
//        int escolha = n.nextInt();
//
//        if (escolha == 1) {
//
//            System.out.println("Digite um lado do quadrado");
//            double n1 = n.nextDouble();
//
//            System.out.println("Digite outro lado");
//            double n2 = n.nextDouble();
//
//            double areaQ = n1 * n2;
//
//            System.out.println(String.format("A area do quadrado é %.1f cm²", areaQ));
//        } else if (escolha == 2) {
//            System.out.println("Informe o raio do circulo");
//
//            double r = n.nextDouble();
//            double areaC = 3.14 * (r * r);
//
//            System.out.println(String.format("A area do circulo é %.1f cm²", areaC));
//        }


//        System.out.println("Digite o numero para ver a tabuada: ");
//        int num = n.nextInt();
//        for (int i = 1; i <= 10; i++) {
//            int resultado = num * i;
//            System.out.println(String.format("%d X %d = %d", num, i, resultado));
//        }

        System.out.println("Calculo fatorial: ");
        int num = n.nextInt();
        int fatorial = 1;
        for (int i = 1; i <= num; i++) {
            fatorial = fatorial * i;
        }
        System.out.print("O fatorial de " + num + " é: " + fatorial);
    }
}
