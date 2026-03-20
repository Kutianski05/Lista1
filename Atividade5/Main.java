package Atividade5;
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Produto produto = new Produto();
        int qtdEstoque = 10;
        System.out.print("Digite o nome do produto: ");
        String nome = scanner.nextLine();
        System.out.print("Digite o preço de custo: ");
        double precoCusto = scanner.nextDouble();
        System.out.print("Digite o preço de venda: ");
        double precoVenda = scanner.nextDouble();
        System.out.print("Quantos produtos deseja retirar do estoque: ");
        int quantidade = scanner.nextInt();
        produto.vender(quantidade);
     
        produto.setProduto(nome, precoCusto, precoVenda, qtdEstoque);
        System.out.println("Lucro presumido: " + produto.lucroPresumido());

        scanner.close();
       

    }
}
