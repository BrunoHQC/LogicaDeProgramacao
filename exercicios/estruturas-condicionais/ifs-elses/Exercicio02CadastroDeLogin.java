import java.util.Scanner;

/*
Eu, como administrador do sistema, gostaria de permitir que os próprios usuário cadastrassem o nome de usuário (login) no sistema para agilizar o processo de migração do sistema antigo para o novo

O usuário não pode deixar vazio "", ou criar um usuário com o login "admin" ou "administrador".
Se o valor entrado for válido, o sistema deverá exibir uma mensagem <nome do usuário> cadastrado com sucesso
Senão o sistema deverá mostrar o erro "Usuário inválido"
 */
public class Exercicio02CadastroDeLogin {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o login: ");
        String login = input.next();
        if (login.equals("") || login.equalsIgnoreCase("admin") || login.equalsIgnoreCase("administrador")){
            System.out.println("Usuário invalido");
        }else {
            System.out.println(login +" cadastrado com sucesso");
        }
    }
}
