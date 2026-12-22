/*
Receba uma idade como entrada
Se idade for maior que 18 imprima "Adulto"
Senão imprima "Ainda não é Adulto"
 */
public class Exercicio05VerificaIdade {
    static void main() {
        int idade = 17;
        //==, !=, >, >=, <, <=
        if (idade >= 18){
            System.out.println("É maior de idade");
        }else{
            System.out.println("Não é maior de idade");
        }
    }
}

