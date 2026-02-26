import java.util.Scanner;
import java.util.Arrays;

public class Searching {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		while (true) {
			System.out.println("\nEnter 1 for linear search :\nEnter 2 for binary search :\nEnter 0 to exit :");

			int no = scanner.nextInt();
			if (no == 0) {
				System.out.println("thank you !!!");
				break;
			} else if (no == 1) {
				System.out.println("linear search :");
				System.out.println("\nEnter the size of element :");
				int size = scanner.nextInt();
				int[] array = new int[size];
				scanner.nextLine();
				for (int i = 0; i < size; i++) {
					System.out.println("Enter the number :");
					array[i] = scanner.nextInt();

				}
				System.out.println("Array elements are: ");
				for (int i = 0; i < size; i++) {
					System.out.print(array[i] + " , ");
				}
				System.out.println("\nEnter the element to be found : ");
				int a = scanner.nextInt();
				boolean found = false;
				for (int i = 0; i < size; i++) {
					if (array[i] == a) {
						System.out.println("Number is found :" + a);
						found = true;
						break;
					}
				}

				if (!found) {
					System.out.println("Element not found in the array.");
				}

			} else if (no == 2) {

				System.out.println("binary search :");
				System.out.println("\nEnter the size of element :");
				int size = scanner.nextInt();
				int[] array = new int[size];
				scanner.nextLine();
				for (int i = 0; i < size; i++) {
					System.out.println("Enter the number :");
					array[i] = scanner.nextInt();

				}
				System.out.println("Array elements are: ");
				for (int i = 0; i < size; i++) {
					System.out.print(array[i] + " , ");
				}
				System.out.println("\nEnter the element to be found : ");
				int a = scanner.nextInt();

				Arrays.sort(array);
				System.out.println("Sorted Array: " + Arrays.toString(array));
				int low = 0, high = size - 1;
				boolean found = false;
				while (low <= high) {
					int mid = (low + high) / 2;
					if (array[mid] == a) {
						System.out.println("Element found at index (in sorted array): " + mid);
						found = true;
						break;
					} else if (array[mid] < a) {
						low = mid + 1;
					} else {
						high = mid - 1;
					}
				}
				if (!found) {
					System.out.println("Element not found in the array.");
				}

			} else {
				System.out.println("Enter number 0,1,2 .");
			}

		}
	}
}
