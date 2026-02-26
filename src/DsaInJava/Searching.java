package DsaInJava;

import java.util.Scanner;

public class Searching {
	public static void main(String[] args) {

		int[] number = { 1, 5, 6, 10, 13, 15, 20, 25, 30 };
		Scanner scanner = new Scanner(System.in);
		while (true) { 
			boolean isElementFound = false;
			System.out.println("Enter the number you searching :");
			int a = scanner.nextInt();
			for (int i = 0; i < number.length; i++) {
				if (a == number[i]) {
					isElementFound = true;
					break;
				}
			}
			if (isElementFound) {
				System.out.println("Element is found !!!");
			}
			else {
				System.out.println("Element not found !!!");
			}
		}
	}
}
