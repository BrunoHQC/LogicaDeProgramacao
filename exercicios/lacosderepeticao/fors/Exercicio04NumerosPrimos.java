import java.util.Scanner;

/*
Receba um número inteiro e determine se ele é primo. Considere que números menores que 2 não são primos.
 */
public class Exercicio04NumerosPrimos {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o número para ver se ele é número primo: ");
        int numero = scanner.nextInt();
        boolean primo = true;
        int resto;
        if (numero >= 2) {
            for (int i = 2; i < numero; i++) {
                resto = numero % i;
                if (resto == 0) {
                    primo = false;
                    break;
                }
            }
        } else {
            primo = false;
        }
        if (primo) {
            System.out.println(numero + " é um numero primo");
        } else {
            System.out.println(numero + " não é um numero primo");
        }
        scanner.close();
    }
}
