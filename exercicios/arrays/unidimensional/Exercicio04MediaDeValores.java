import java.util.Scanner;

/*
Armazene cinco números em um array. Calcule a média e informe quais números estão acima, abaixo ou exatamente na média.
 */
public class Exercicio04MediaDeValores {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        double[] numeros = new double[5];
        double soma = 0;
        double media;
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o número para a posição " + i);
            numeros[i] = scanner.nextDouble();
            soma += numeros[i];
        }
        media = soma / numeros.length;
        System.out.println("Média = " + media);
        System.out.print("Números acima da média: ");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > media) {
                System.out.print(numeros[i] + " ");
            }
        }
        System.out.println();
        System.out.print("Números abaixo da média: ");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] < media) {
                System.out.print(numeros[i] + " ");
            }
        }
        System.out.println();
        System.out.print("Números na média: ");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == media) {
                System.out.print(numeros[i] + " ");
            }
        }
        scanner.close();
    }
}
