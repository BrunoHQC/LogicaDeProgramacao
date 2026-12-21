import java.util.Scanner;

public class Aula04ExercicioLogin {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        final String login = "Brunohqc";
        final String password = "123";
        while (true) {
            System.out.println("Digite seu login");
            String loginDigitado = scanner.nextLine();
            System.out.println("Digite sua senha");
            String passwordDigitado = scanner.nextLine();
            if (login.equals(loginDigitado) && password.equals(passwordDigitado)) {
                System.out.println("ACESSO CONCEDIDO");
                break;
            }
            System.out.println("ACESSO NEGADO");
        }
    }
}
