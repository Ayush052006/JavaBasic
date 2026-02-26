import java.util.Scanner;

public class OddEvenCounter {

	public static void countOddEven(int L, int R) {
		int oddCount = 0;
		int evenCount = 0;

		for (int i = L; i <= R; i++) {
			if (i % 2 == 0) {
				evenCount++;
			} else {
				oddCount++;
			}
		}

		System.out.println("Odd numbers: " + oddCount);
		System.out.println("Even numbers: " + evenCount);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the lower number :");
		int L = sc.nextInt();
		System.out.println("Enter the  upper number :");
		int R = sc.nextInt();

		countOddEven(L, R);
		
		
		System.out.println("\nEven number in the range");
		for (int i = L; i <= R; i++) {
			if (i % 2 == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println("\nOdd numbers in the range:");

		for (int i = L; i <= R; i++) {
			if (i % 2 != 0) {
				System.out.print(i + " ");

			}

		}
	}
}
