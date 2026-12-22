import java.util.Scanner;

/*
Receba um número inteiro não negativo de até 20 e calcule seu fatorial. Exemplo: 5! = 120. Considere que 0! = 1.
 */
public class Exercicio03Fatorial {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira o número entre 0 e 20 para calcular o fatorial");
        int numA = scanner.nextInt();
        if (numA >= 0 && numA <= 20) {
            long result = 1;
            for (int i = numA; i > 0; i--) {
                result = result * i;
            }
            System.out.println(numA + "! = " + result);
        } else {
            System.out.println("Número inválido, insira um numero inteiro, não negativo e entre 0 e 20:");
        }
        scanner.close();
    }
}
