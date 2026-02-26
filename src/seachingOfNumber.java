
import java.util.Scanner;
import java.util.Arrays;

public class seachingOfNumber {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println("\nEnter 1 for linear search :");
			System.out.println("Enter 2 for binary search :");
			System.out.println("Enter 0 to exit :");

			int choice = scanner.nextInt();

			if (choice == 0) {
				System.out.println("Thank you !!!");
				break;
			} else if (choice == 1 || choice == 2) {
				System.out.println("Enter the size of the array:");
				int size = scanner.nextInt();
				int[] array = readArray(scanner, size);

				System.out.println("Array elements are:");
				printArray(array);

				System.out.println("\nEnter the element to be found:");
				int target = scanner.nextInt();

				if (choice == 1) {
					linearSearch(array, target);
				} else {
					binarySearch(array, target);
				}
			} else {
				System.out.println("Invalid input. Please enter 0, 1, or 2.");
			}
		}

		scanner.close();
	}

	
	public static int[] readArray(Scanner scanner, int size) {
		int[] array = new int[size];
		for (int i = 0; i < size; i++) {
			System.out.println("Enter number " + (i + 1) + ":");
			array[i] = scanner.nextInt();
		}
		return array;
	}

	
	public static void printArray(int[] array) {
		for (int num : array) {
			System.out.print(num + " , ");
		}
		System.out.println();
	}


	public static void linearSearch(int[] array, int target) {
		boolean found = false;
		for (int i = 0; i < array.length; i++) {
			if (array[i] == target) {
				System.out.println("Element found at index: " + i);
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("Element not found in the array.");
		}
	}


	public static void binarySearch(int[] array, int target) {
		Arrays.sort(array);
		System.out.println("Sorted Array: " + Arrays.toString(array));

		int low = 0, high = array.length - 1;
		boolean found = false;

		while (low <= high) {
			int mid = (low + high) / 2;

			if (array[mid] == target) {
				System.out.println("Element found at index (in sorted array): " + mid);
				found = true;
				break;
			} else if (array[mid] < target) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}
		}

		if (!found) {
			System.out.println("Element not found in the array.");
		}
	}
}
