
import java.util.Scanner;

public class arrayutilproject {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println(
					"\nEnter your choice \nEnter 0 to exit \nEnter 1 for int array \nEnter 2 for float array \nEnter 3 for string array ");
			int number = scanner.nextInt();
			if (number == 0) {
				System.out.println("Exit!!!");
				break;
			}
			if (number == 1) {

				handleIntArray(scanner);
				break;
			}
			if (number == 2) {
				handleFloatArray(scanner);
				break;
			}
			if (number == 3) {
				handleStringArray(scanner);
				break;
			} else
				System.out.println("Invalid choice, please try again.");
		}
	}

	public static void handleIntArray(Scanner scanner) {
		System.out.println("Int Array");
		System.out.println("Enter the number of elements to store in the array: ");
		int size = scanner.nextInt();
		int[] array = new int[size];
		System.out.println("Enter the elements of the array: ");
		for (int i = 0; i < size; i++) {
			array[i] = scanner.nextInt();
		}
		System.out.println("Array elements are: ");
		for (int i = 0; i < size; i++) {
			System.out.print(array[i] + "  ,");
		}

	}

	private static void handleFloatArray(Scanner scanner) {
		System.out.println("Float Array");
		System.out.println("Enter the number of elements to store in the array: ");
		int size = scanner.nextInt();
		float[] array = new float[size];
		System.out.println("Enter the elements of the array: ");
		for (int i = 0; i < size; i++) {
			array[i] = scanner.nextFloat();
		}
		System.out.println("Array elements are: ");
		for (int i = 0; i < size; i++) {
			System.out.print(array[i] + "  ,");
		}

	}

	private static void handleStringArray(Scanner scanner) {
		System.out.println("String Array");
		System.out.println("Enter the number of elements to store in the array: ");
		int size = scanner.nextInt();
		String[] array = new String[size];
		scanner.nextLine(); // Consume the newline left by nextInt()
		System.out.println("Enter the elements of the array: ");
		for (int i = 0; i < size; i++) {
			array[i] = scanner.nextLine();
		}
		System.out.println("Array elements are: ");
		for (int i = 0; i < size; i++) {
			System.out.println(array[i] + "  ,");
		}
	}
}
