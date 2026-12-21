import java.util.Scanner;

/*
Receba dois números e uma operação matemática (+, -, *, /). Exiba o resultado da operação escolhida.
Trate operações inválidas e divisões por zero.
 */
public class Exercicio04Calculadora {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        double numero1;
        double numero2;
        String operacao;
        System.out.println("Digite o 1º numero: ");
        numero1 = scanner.nextDouble();
        System.out.println("Escolha a operação: ");
        operacao = scanner.next();
        System.out.println("Digite o 2º numero: ");
        numero2 = scanner.nextDouble();
        switch (operacao) {
            case "+":
                System.out.println(numero1 + " " + operacao + " " + numero2 + " = " + (numero1 + numero2));
                break;
            case "-":
                System.out.println(numero1 + " " + operacao + " " + numero2 + " = " + (numero1 - numero2));
                break;
            case "*":
                System.out.println(numero1 + " " + operacao + " " + numero2 + " = " + (numero1 * numero2));
                break;
            case "/":
                if (numero2 == 0) {
                    System.out.println("Divisão por 0 não suportada");
                } else {
                    System.out.println(numero1 + " " + operacao + " " + numero2 + " = " + (numero1 / numero2));
                }
                break;
            default:
                System.out.println("Operação inválida!");
                break;
        }
        scanner.close();
    }
}
