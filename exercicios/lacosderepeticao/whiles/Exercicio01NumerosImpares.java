import java.util.Scanner;

/*
Eu como usuário gostaria de um sistema que imprimisse todos os números impares até o numero que o usuário digitar
 */
public class Exercicio01NumerosImpares {
    static void main() {
        Scanner Teclado = new Scanner(System.in);
        System.out.println("Digite o numero: ");
        int valorFinal = Teclado.nextInt();
        int i = 0;
        while (i <= valorFinal) {
            if (i % 2 != 0) {
                System.out.println("i = " + i);
            }
            i = i + 1;
        }
    }
}
