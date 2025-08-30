import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, k;
        boolean encontrado = false;

        System.out.print("¿Cuántos números deseas ingresar? ");
        n = sc.nextInt();

        int[] arreglo = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Ingresa un valor: ");
            arreglo[i] = sc.nextInt();
        }

        System.out.print("Ingresa el valor de k: ");
        k = sc.nextInt();

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arreglo[i] + arreglo[j] == k) {
                    System.out.println("Par encontrado: " + arreglo[i] + " + " + arreglo[j] + " = " + k);
                    encontrado = true;
                }
            }
        }

        if (!encontrado) {
            System.out.println("No existe ningún par que sume " + k);
        }

        sc.close();
    }
}

