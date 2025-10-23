public class Main {
    public static void main(String[] args){
        String nome = "Lucas";

        System.out.println(String.format("Ola %s", nome));
        System.out.println("Tudo bem");

        int n1 = 10;
        int n2 = 5;
        int soma = n1 + n2;
        int sub = n1 - n2;
        double media = (5.6 + 7.4 + 9) / 3;

        System.out.println(media);
        System.out.println(sub);


        int idade = 19;
        double valor = 55.999;

        System.out.println(String.format("Meu nome é %s, tenho %d anos e gastei R$%.2f", nome, idade, valor));

        int temperatura = 40;
        double fahrenheit = (temperatura * 1.8) + 32;


        System.out.println(String.format("%.0f ºF", fahrenheit));


        int nota1 = 5;
        int nota2 = 4;
        double m = (double) (nota1 + nota2) / 2;
        System.out.println(m);

        double x = 5.5;
        int y = (int) x;
        System.out.println(y);

        char letra = 'L';
        String palavra = "ucas";
        System.out.println(letra + palavra);

        double precoProduto = 10.50;
        int qtd = 5;
        double total = precoProduto * qtd;
        System.out.println(String.format("Total: R$ %.2f", total));

        double valorEmDolares = 50;
        double reais = 4.94;
        double conversao = valorEmDolares * reais;
        System.out.println(String.format("R$%.2f", conversao));

        double precoOriginal = 550.90;
        double percentualDesconto = 0.1;
        double desconto = precoOriginal * percentualDesconto;
        double totalValor = precoOriginal - desconto;
        System.out.println(String.format("Com desconto: %.2f", totalValor));
    }
}
