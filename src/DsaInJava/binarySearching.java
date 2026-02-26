package DsaInJava;

import java.util.Arrays;
import java.util.Scanner;

public class binarySearching {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int[] arr = { 40, 21, 61, 45, 75, 80, 12, 19, 9, 35, 55, 65 };
		int first = 0;
		int mid =0;
		int last =0;
		while (true) {
			sorting(arr);
			System.out.println("Enter the number you searching :");
			int a = scanner.nextInt();
			if (arr[mid] < a) {
				first = mid + 1;
			} else if (arr[mid] == a) {
				System.out.println("Element is found at index: " + mid);
				break;
			} else {
				last = mid - 1;
			}
			mid = (first + last) / 2;
			if (first > last) {
				System.out.println("Element is not found!");
			}
		}
	}


	private static void sorting(int[] arr) {

		Arrays.sort(arr);
	}
}
