import java.util.Scanner;

public class SalarioPercentual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Salário atual: R$ ");
        double salario = sc.nextDouble();

        System.out.print("Percentual de aumento (%): ");
        double percentual = sc.nextDouble();

        double valorAumento = salario * (percentual / 100);
        double novoSalario = salario + valorAumento;

        System.out.println("Cálculo do aumento: " + salario + " * (" + percentual + "/100) = R$ " + valorAumento);
        System.out.println("Novo salário: " + salario + " + " + valorAumento + " = R$ " + novoSalario);

        sc.close();
    }
}
