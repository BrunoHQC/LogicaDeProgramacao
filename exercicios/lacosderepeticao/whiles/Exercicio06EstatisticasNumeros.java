import java.util.Scanner;

/*
Receba números inteiros até que o usuário digite 0. Ao finalizar, exiba a quantidade de números informados, a soma, a média, o maior e o menor número.
 O zero não deve entrar nos cálculos. Trate o caso em que nenhum número é informado.
 */
public class Exercicio06EstatisticasNumeros {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int numeroDigitado;
        int soma = 0;
        double media;
        int quantidade = 0;
        int maior = 0;
        int menor = 0;
        while (true) {
            System.out.println("Digite o numero inteiro: ");
            numeroDigitado = scanner.nextInt();
            if (numeroDigitado == 0) {
                break;
            }
            if (quantidade == 0){
                maior = numeroDigitado;
                menor = numeroDigitado;
            }
            soma += numeroDigitado;
            quantidade += 1;
            if (numeroDigitado > maior) {
                maior = numeroDigitado;
            }
            if (numeroDigitado < menor) {
                menor = numeroDigitado;
            }
        }
        System.out.println("Finalizado");
        if (quantidade > 0) {
            media = (double) soma / quantidade;
            System.out.println("Quantidade de números informados: " + quantidade);
            System.out.println("Soma dos números informados: " + soma);
            System.out.println("Média dos números informados: " + media);
            System.out.println("Maior dos números informados: " + maior);
            System.out.println("Menor dos números informados: " + menor);
        } else {
            System.out.println("Você não informou nenhum número"); 
        }
        scanner.close();
    }
}
