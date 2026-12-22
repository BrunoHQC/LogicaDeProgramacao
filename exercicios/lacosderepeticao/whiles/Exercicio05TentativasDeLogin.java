import java.util.Scanner;

/*
Crie um sistema de login com usuário e senha previamente definidos.
O usuário terá no máximo três tentativas. Informe quantas tentativas restam e bloqueie o acesso após três erros.
 */
public class Exercicio05TentativasDeLogin {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        final String login = "brunohqc";
        final String senha = "bruno123";
        int tentativasLogin = 3;
        while (tentativasLogin > 0) {
            System.out.println("Digite seu login: ");
            String login2 = scanner.next();
            System.out.println("Digite sua senha: ");
            String senha2 = scanner.next();
            if (login2.equals(login) && senha2.equals(senha)) {
                System.out.println("Login realizado com sucesso.");
                break;
            } else {
                tentativasLogin -= 1;
                System.out.println("Login ou senha incorretos, você possui " + tentativasLogin + " tentativas.");
            }
        }
        if (tentativasLogin == 0) {
            System.out.println("Suas tentativas de login acabaram, bloqueamos sua conta.");
        }
        scanner.close();
    }
}
