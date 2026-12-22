/*
Dado um determinado salário
se o salário for maior que 4500 imprima 30% do valor
senão imprima 15% do valor
Desafio: Utilize apenas uma variável para guardar  o resultado e imprimir no final
Desafio2: Diga na impressão se é 30% ou 10%
 */
public class Exercicio03CalculadoraImpostoComCondicional {
    static void main() {
        float salario = 4700.50F;
        float resultado = 0F;
        String porcentagem = "30%";
        if (salario > 4700){
            resultado = salario * 0.30F;
            porcentagem = "15%";
        }else {
           resultado = salario * 0.15F;
        }
        System.out.println("O valor final em porcentagem de "+porcentagem+" é de "+resultado);
    }
}
