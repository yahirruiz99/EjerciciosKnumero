import java.util.Scanner;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("¿Cuántos números deseas ingresar? ");
        int n = scanner.nextInt();

        int[] numeros = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Ingresa un número: ");
            numeros[i] = scanner.nextInt();
        }

        System.out.print("Ingresa el valor de k: ");
        int k = scanner.nextInt();

        HashSet<Integer> vistos = new HashSet<>();

        boolean encontrado = false;

        // numero por numero
        for (int i = 0; i < n; i++) {
            int actual = numeros[i];
            int complemento = k - actual;

            // ver si ya existe un par
            if (vistos.contains(complemento)) {
                System.out.println("Par encontrado: " + complemento + " + " + actual + " = " + k);
                encontrado = true;
            }

            vistos.add(actual);
        }

        if (!encontrado) {
            System.out.println("No existe ningún par que sume " + k);
        }

        scanner.close();
    }
}
