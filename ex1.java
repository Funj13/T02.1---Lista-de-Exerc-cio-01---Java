import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite inteiros (positivos ou negativos). Digite -1 para terminar:");

        long sumario = 0;
        int contador = 0;
        int max = 0;
        int min = 0;

        while (true) {
            System.out.print("Número: ");
            int n = sc.nextInt();
            if (n == -1) break;
            sumario += n;
            if (contador == 0) {
                max = n;
                min = n;
            } else {
                if (n > max) max = n;
                if (n < min) min = n;
            }
            contador++;
        }

        if (contador == 0) {
            System.out.println("Nenhum número digitado.");
        } else {
            double avg = (double) sumario / contador;
            System.out.println("Quantidade de números: " + contador);
            System.out.println("Maior número: " + max);
            System.out.println("Menor número: " + min);
            System.out.printf("Média: %.2f%n", avg);
        }

        scanner.close();
    }
}
