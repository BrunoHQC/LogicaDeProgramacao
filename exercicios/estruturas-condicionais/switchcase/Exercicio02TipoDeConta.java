//*Como gerente eu gostaria que meus usuários pudessem digitar o tipo da conta e o sistema imprima qual a porcentagem de juros que aquela
// conta irá oferecer. com o intuito de agilizar o acesso as informações
//Os tipos das contas São
//CONTA_POUPANCA 0.05%
//CONTA_CORRENTE 0.02%
//CONTA_INVESTIMENTO 0.1%
//Caso a conta não exista imprima conta não existente
public class Exercicio02TipoDeConta {
    static void main() {
        String tipoConta = "CONTA_POUPANCA";
        switch (tipoConta) {
            case "CONTA_POUPANÇA":
                System.out.println("0.05%");
                break;
            case "CONTA_CORRENTE":
                System.out.println("0.02%");
                break;
            case "CONTA_INVESTIMENTO":
                System.out.println("0.1%");
                break;
            default:
                System.out.println("CONTA INEXISTENTE");
        }
    }
}
