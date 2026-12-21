import java.util.Scanner;

/*
Receba três valores que representam os lados de um triângulo.
 Verifique se é possível formar um triângulo. Caso seja possível, informe se ele é equilátero, isósceles ou escaleno.
 */
public class Exercicio09ClassificacaoTriangulos {
    static void main() {
        float ladoA;
        float ladoB;
        float ladoC;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira o lado A do triangulo: ");
        ladoA = scanner.nextFloat();
        System.out.println("Insira o lado B do triângulo: ");
        ladoB = scanner.nextFloat();
        System.out.println("Insira o lado C do triângulo: ");
        ladoC = scanner.nextFloat();
        if (ladoA+ladoB > ladoC && ladoA+ladoC > ladoB && ladoB + ladoC > ladoA){
            if (ladoA == ladoB && ladoA == ladoC){
                System.out.println("É um triângulo Equilátero");
            } else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
                System.out.println("É um triângulo Isósceles");
            }else {
                System.out.println("É um triângulo Escaleno");
            }
        }else{
            System.out.println("Não é possivel formar triângulo");
        }
    }
}
