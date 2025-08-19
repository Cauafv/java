import java.util.Scanner;

public class Soma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Número 1: ");
        int n1 = sc.nextInt();

        System.out.print("Número 2: ");
        int n2 = sc.nextInt();

        System.out.print("Número 3: ");
        int n3 = sc.nextInt();

        System.out.print("Número 4: ");
        int n4 = sc.nextInt();

        int soma = n1 + n2 + n3 + n4;

        System.out.println("Cálculo: " + n1 + " + " + n2 + " + " + n3 + " + " + n4 + " = " + soma);

        sc.close();
    }
}
