import java.util.Scanner;

/*
Receba a quantidade de termos desejados, entre 1 e 40, e exiba a sequência de Fibonacci começando por 0 e 1.
 */
public class Exercicio05SequenciaFibonacci {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a quantidade de termos desejados entre 1 e 40: ");
        int termos = scanner.nextInt();
        if (termos > 0 && termos <= 40) {
            int atual = 0;
            int proximo = 1;
            int soma;
            for (int i = 0; i < termos; i++) {
                System.out.print(atual + " ");
                soma = atual + proximo;
                atual = proximo;
                proximo = soma;
            }
        } else {
            System.out.println("Número incorreto.");
        }
        scanner.close();
    }
}
