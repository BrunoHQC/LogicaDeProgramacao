import java.util.Scanner;

/*
Apresente um cardápio com cinco produtos, cada um com código e preço. Receba o código do produto e a quantidade desejada.
 Exiba o nome do produto e o valor total da compra. Trate códigos e quantidades inválidos.
 */
public class Exercicio05CardapioDeLanchonete {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int codProduto;
        int quantidade;
        String produto = null;
        double valorUnitario = 0;
        double valorFinal;
        System.out.println("--------------------------");
        System.out.println(" 1 |Hambúrguer  | R$15,99");
        System.out.println(" 2 |Hot dog     | R$ 9,99");
        System.out.println(" 3 |Temaki      | R$17,99");
        System.out.println(" 4 |Taco        | R$18,99");
        System.out.println(" 5 |Burrito     | R$12,99");
        System.out.println("--------------------------");
        System.out.println("Escolha o produto: ");
        codProduto = scanner.nextInt();
        System.out.println("Escolha a quantidade: ");
        quantidade = scanner.nextInt();
        if (quantidade > 0 && codProduto > 0 && codProduto <= 5) {
            switch (codProduto) {
                case 1:
                    valorUnitario = 15.99;
                    produto = "Hambúrguer";
                    break;
                case 2:
                    valorUnitario = 9.99;
                    produto = "Hot dog";
                    break;
                case 3:
                    valorUnitario = 17.99;
                    produto = "Temaki";
                    break;
                case 4:
                    valorUnitario = 18.99;
                    produto = "Taco";
                    break;
                case 5:
                    valorUnitario = 12.99;
                    produto = "Burrito";
                    break;
            }
            valorFinal = valorUnitario * quantidade;
            System.out.println("--------------------------");
            System.out.println("Produto: " + produto);
            System.out.println("Quantidade: " + quantidade);
            System.out.println("--------------------------");
            System.out.println("Valor Total: R$ " + valorFinal);
        } else {
            System.out.println("Produto/Quantidade invalida.");
        }
        scanner.close();
    }
}
