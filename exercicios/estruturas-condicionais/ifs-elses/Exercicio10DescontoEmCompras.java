import java.util.Scanner;

/*
Receba o valor de uma compra. Compras abaixo de R$100 não possuem desconto.
 De R$100 até menos de R$500 recebem 10% de desconto. A partir de R$500 recebem 15%. Exiba o valor original, o desconto e o valor final.
 */
public class Exercicio10DescontoEmCompras {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        double valorCompra;
        double desconto;
        double valorFinal;
        System.out.println("Valor da compra: ");
        valorCompra = scanner.nextDouble();
        if (valorCompra >= 0) {
            if (valorCompra < 100) {
                desconto = 0;
            } else if (valorCompra < 500) {
                desconto = (valorCompra * 10) / 100;
            } else {
                desconto = (valorCompra * 15) / 100;
            }
            valorFinal = valorCompra - desconto;
            System.out.println("Valor da compra: " + valorCompra);
            System.out.println("Desconto: " + desconto);
            System.out.println("Valor final: " + valorFinal);
        } else {
            System.out.println("Insira um valor válido!");
        }
        scanner.close();
    }
}
