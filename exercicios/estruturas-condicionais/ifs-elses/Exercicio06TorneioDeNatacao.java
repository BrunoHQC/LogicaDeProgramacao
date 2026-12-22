import java.util.Scanner;

/*
Eu como usuário gostaria de ter o nome e a idade de participantes de um torneio de natação e que o sistema imprimisse da seguinte forma
Menor que 10 anos: <Nome> Participará da categoria infantil
Entre 11 e 15 anos: <Nome> Participará da categoria Juvenil
Entre 16 e 19 anos: <Nome> Participara da categoria Pré-Adulto
Acima de 20 anos: <Nome> Participara da categoria Adulto
Para que eu possa rapidamente classificar todos os participantes
 */
public class Exercicio06TorneioDeNatacao {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = input.next();
        System.out.println("Digite sua idade: ");
        int idade = input.nextInt();
        String categoria = "";
        String resultado = nome + " Participará da categoria ";
        if (idade <= 10) {
            categoria = "Infantil";
        } else if (idade >= 11 && idade <= 15) {
            categoria = "Juvenil";
        } else if (idade >= 16 && idade <= 19) {
            categoria = "Pré-Adulto";
        } else {
            categoria = "Adulto";
        }
        System.out.println(resultado + categoria);
    }
}
