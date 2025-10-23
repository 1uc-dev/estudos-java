import java.util.Scanner;

public class ContaBanco {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double saldoInicial = 2500;
        int opcao = 0;
        System.out.println(String.format("""
                ********************************
                Dados do cliente: \n
                Nome:                Lucas
                Conta:               Corrente
                Saldo inicial:       R$ %.2f
                ******************************** \n
                """, saldoInicial));
        System.out.println("Operações \n");
        String menu = """
                1- Consultar saldo
                2- Receber valor
                3- Transferir valor
                4- Sair
                """;
        while (opcao != 4) {
            System.out.println(menu);
            opcao = scan.nextInt();
            if (opcao == 1) {
                System.out.println(String.format("\nSaldo: R$ %.2f\n", saldoInicial));
            } else if (opcao == 2) {
                System.out.println("Informe o valor a receber: ");
                double valor = scan.nextDouble();
                saldoInicial += valor;
                System.out.println(String.format("\nSaldo atualizado: R$%.2f\n", saldoInicial));
            } else if (opcao == 3) {
                System.out.println("Informe o valor para transferir");
                double valor = scan.nextDouble();
                if (valor > saldoInicial) {
                    System.out.println("\nNão ha saldo para realizar a transferencia\n");
                } else {
                    saldoInicial -= valor;
                    System.out.println(String.format("\nSaldo atualizado: R$%.2f\n", saldoInicial));
                }
            } else if (opcao != 4) {
                System.out.println("\nOpção invalida\n");
            }
        }
    }
}
