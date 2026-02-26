import java.util.Scanner;

public class ArithmeticeException {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the value of a :");
		int a = scanner.nextInt();
		System.out.println("Enter the value of b :");
		int b = scanner.nextInt();
		try {
			int c = a / b;
			System.out.println(c);
		} catch (Exception e) {
			System.out.println("\n     Arithmetic exception !!!");
		} finally {
			System.out.println("Exception handling !!!");
		}
	}
}
