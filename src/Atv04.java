
import java.util.Scanner;

public class Atv04 {
    public static int maiorElemento(int[] v, int n) {
        if (n == 1) {
            return v[0];
        }

        int maiorDoResto = maiorElemento(v, n - 1);

        if (v[n - 1] > maiorDoResto) {
            return v[n - 1];
        } else {
            return maiorDoResto;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;

        System.out.print("Digite a quantidade de elementos do vetor: ");
        n = scanner.nextInt();

        int[] v = new int[n];

        System.out.println("Digite os elementos do vetor:");
        for (int i = 0; i < n; i++) {
            v[i] = scanner.nextInt();
        }

        int maior = maiorElemento(v, n);

        System.out.println("Maior elemento: " + maior);

        scanner.close();
    }
}