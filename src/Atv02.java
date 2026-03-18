
import java.util.Scanner;

public class Atv02 {
    public static void imprimirInvertido(int n, Scanner scanner) {
        if (n == 0) {
            return;
        }

        int valor = scanner.nextInt();
        imprimirInvertido(n - 1, scanner);
        System.out.print(valor + " ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;

        System.out.print("Digite a quantidade de números: ");
        n = scanner.nextInt();

        System.out.println("Digite os números:");
        imprimirInvertido(n, scanner);

        scanner.close();
    }
}