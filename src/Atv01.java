
import java.util.Scanner;

public class Atv01 {
    public static int potencia(int x, int y) {
        if (y == 0) {
            return 1;
        }
        return x * potencia(x, y - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int x, y;

        System.out.print("Digite o valor de x: ");
        x = scanner.nextInt();

        System.out.print("Digite o valor de y: ");
        y = scanner.nextInt();

        System.out.println("Resultado: " + potencia(x, y));

        scanner.close();
    }
}