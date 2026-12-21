import java.util.Scanner;

/*
Receba o nome e três notas de um aluno. Calcule a média. Se for igual ou superior a 7, informe que foi aprovado.
 Entre 5 e menos de 7, recuperação. Abaixo de 5, reprovado. Não aceite notas fora do intervalo de 0 a 10.
 */
public class Exercicio11AprovacaoDeAluno {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        String nomeAluno;
        double nota1;
        double nota2;
        double nota3;
        double media;
        String situacao;
        System.out.println("Digite o nome do aluno: ");
        nomeAluno = scanner.nextLine();
        System.out.println("Digite a nota 1:");
        nota1 = scanner.nextDouble();
        System.out.println("Digite a nota 2:");
        nota2 = scanner.nextDouble();
        System.out.println("Digite a nota 3:");
        nota3 = scanner.nextDouble();
        if ((nota1 >= 0 && nota1 <= 10) && (nota2 >= 0 && nota2 <= 10) && (nota3 >= 0 && nota3 <= 10)) {
            media = (nota1 + nota2 + nota3) / 3;
            if (media < 5) {
                situacao = "Reprovado";
            } else if (media < 7) {
                situacao = "Recuperação";
            } else {
                situacao = "Aprovado";
            }
            System.out.println("Aluno: " + nomeAluno);
            System.out.println("Média: " + media);
            System.out.println("Situação: " + situacao);
        } else {
            System.out.println("Digite uma nota válida e de 0 a 10");
        }
        scanner.close();
    }
}
