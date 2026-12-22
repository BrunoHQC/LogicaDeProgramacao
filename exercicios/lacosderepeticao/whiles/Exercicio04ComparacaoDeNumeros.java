import java.util.Scanner;

public class Exercicio04ComparacaoDeNumeros {
    static void main() {
        int desejaContinuar = 1;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("PLAYER 1: Digite um número de 1 a 10");
            int num1 = scanner.nextInt();
            System.out.println("PLAYER 2: Digite um número de 1 a 10");
            int numero2 = scanner.nextInt();
            if (num1 == numero2){
                System.out.println("Numeros iguais");
            }else {
                System.out.println("Numeros Diferentes");
            }
            System.out.println("---------------------------");
            System.out.println("Deseja continuar ?");
            System.out.println("1.Sim");
            System.out.println("2.Não");
            desejaContinuar = scanner.nextInt();
        }while (desejaContinuar == 1);
    }
}
