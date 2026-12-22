import java.util.Scanner;
/*
Armazene 10 números inteiros informados pelo usuário em um array.
Exiba o maior e o menor número e suas respectivas posições no array. Em caso de empate, informe a primeira posição.
 */
public class Exercicio03MaiorEMenor {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o numero pra posição " + i);
            numeros[i] = scanner.nextInt();
        }
        int maior = numeros[0];
        int menor = numeros[0];
        int posicaoMaior = 0;
        int posicaoMenor = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
                posicaoMaior = i;
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
                posicaoMenor = i;
            }
        }
        System.out.println("Maior numero : " + maior + " Posição : " + posicaoMaior);
        System.out.println("Menor numero : " + menor + " Posição : " + posicaoMenor);
        scanner.close();
    }
}
