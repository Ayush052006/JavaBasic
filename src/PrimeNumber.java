import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		//int number = 5;
		System.out.println("ENTER NUMBER :");
		int number = scanner.nextInt();
		int noOfFactors = 2;

		if (number == 1) {
			System.out.println(number + "is neither PRIME nor COMPOSITE");
		} else {
			for (int i = 1; i <= number-1; i++) {
				if (number % i == 0) {
					noOfFactors++;
				}
			}

			if (noOfFactors == 2) {
				System.out.println(number + " is PRIME.");
			} else {
				System.out.println(number + " is NOT PRIME.");
			}
		}

	}
}
