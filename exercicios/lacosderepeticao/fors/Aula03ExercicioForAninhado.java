/*
Eu como usuário gostaria de um sistema que fizesse automaticamente a tabuada de 1 a 10
 */
public class Aula03ExercicioForAninhado {
    static void main() {
        for (int i = 1; i <= 10 ; i++) {
            System.out.println("Fazendo tabuada do númeo: "+ i);
            for (int j = 1; j <= 10 ; j++){
                System.out.println(i  +" X "+ j +" = "+ (i*j));
            }
        }
    }
}
