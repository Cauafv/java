import java.util.Scanner;

public class SalarioFinal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Salário base: R$ ");
        double salarioBase = sc.nextDouble();

        double gratificacao = salarioBase * 0.05;
        double imposto = salarioBase * 0.07;
        double salarioFinal = salarioBase + gratificacao - imposto;

        System.out.println("Cálculo: " + salarioBase + " + (" + salarioBase + " * 0.05) - ("
                           + salarioBase + " * 0.07) = R$ " + salarioFinal);

        sc.close();
    }
}
