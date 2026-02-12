
import java.util.Scanner;

public class ex2 {
	public static boolean isValid(String s) {
		String cleaned = s.replace(" ", "");
		if (cleaned.length() <= 1) return false;
		int sumario = 0;
		boolean doubleDigit = false;
		for (int i = cleaned.length() - 1; i >= 0; i--) {
			char c = cleaned.charAt(i);
			if (!Character.isDigit(c)) return false;
			int digit = c - '0';
			if (doubleDigit) {
				digit = digit * 2;
				if (digit > 9) digit -= 9;
			}
			sumario += digit;
			doubleDigit = !doubleDigit;
		}
		return sumario % 10 == 0;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Digite uma sequência de dígitos (espaços permitidos). Digite ENTER para validar:");
		String line = scanner.nextLine();
		if (isValid(line)) {
			System.out.println("Válido");
		} else {
			System.out.println("Inválido");
		}
		scanner.close();
	}
}

