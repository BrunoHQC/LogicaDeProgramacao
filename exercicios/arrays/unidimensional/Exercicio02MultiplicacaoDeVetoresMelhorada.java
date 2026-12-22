import java.util.Scanner;

public class Exercicio02MultiplicacaoDeVetoresMelhorada {
    static void main() {
        int[] array1 = new int[3];
        int[] array2 = new int[3];
        int[] array3 = new int[3];
        Scanner scanner = new Scanner(System.in);
        String resultadoMultiplicacaoArrays = " ";
        for (int i = 0; i < array1.length; i++) {
            System.out.println("Vetor 1, posição " + i + ": ");
            array1[i] = scanner.nextInt();
            System.out.println("Vetor 2, posição " + i + ": ");
            array2[i] = scanner.nextInt();
            array3[i] = array1[i] * array2[i];
            resultadoMultiplicacaoArrays = resultadoMultiplicacaoArrays + array3[i] + ": ";
        }
        System.out.println(resultadoMultiplicacaoArrays);
    }
}

