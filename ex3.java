import java.util.Scanner;

public class ex3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Digite a primeira cadeia de DNA:");
		String s1 = scanner.nextLine().trim();

		System.out.println("Digite a segunda cadeia de DNA:");
		String s2 = scanner.nextLine().trim();

		if (s1.length() != s2.length()) {
			System.out.println("As cadeias devem ter o mesmo tamanho.");
			scanner.close();
			return;
		}

		int diferencas = 0;
		for (int i = 0; i < s1.length(); i++) {
			if (s1.charAt(i) != s2.charAt(i)) {
				diferencas = diferencas + 1;
			}
		}

		System.out.println("Distância de Hamming: " + diferencas);
		scanner.close();
	}
}

