
import java.util.Scanner;

public class Atv03 {
    public static void decimalParaBinario(int n) {
        if (n > 1) {
            decimalParaBinario(n / 2);
        }
        System.out.print(n % 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numero;

        System.out.print("Digite um número decimal: ");
        numero = scanner.nextInt();

        System.out.print("Binário: ");
        if (numero == 0) {
            System.out.print(0);
        } else {
            decimalParaBinario(numero);
        }

        scanner.close();
    }
}