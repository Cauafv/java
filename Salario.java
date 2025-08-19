import java.util.Scanner;

public class Salario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Salário atual: R$ ");
        double salario = sc.nextDouble();

        double aumento = salario * 0.25;
        double novoSalario = salario + aumento;

        System.out.println("Cálculo: " + salario + " + (" + salario + " * 0.25) = R$ " + novoSalario);

        sc.close();
    }
}
