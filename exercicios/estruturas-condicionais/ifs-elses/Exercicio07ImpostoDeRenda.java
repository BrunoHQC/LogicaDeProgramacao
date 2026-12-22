public class Exercicio07ImpostoDeRenda {
    static void main() {
        double salario = 23500D;
        if (salario <= 1903.98) {
            System.out.println("Isento");
        } else if (salario >= 1903.99 && salario <= 2826.65) {
            System.out.println("7.5% "+ (salario * 0.075));
        } else if (salario >= 2826.66 && salario <= 3751.05) {
            System.out.println("25.5% "+ (salario * 0.225));
        }else {
            System.out.println("27.5% "+ (salario * 0.275));
        }
    }
}
