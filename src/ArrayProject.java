import java.util.Scanner;

public class ArrayProject {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		while (true) {
			System.out.println(
					"\n Enter your choose \n Enter 0 to exit \n Enter 1 for int array \n Enter 2 for float array \n Enter 3 for string array ");
			int number = scanner.nextInt();
			if (number == 0) {
				System.out.println("Exit !!!");
				break;
			}
			if (number == 1) {
				System.out.println("Int Array");
				System.out.println(" Number of element store in array ");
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
			if (number == 2) {
				System.out.println("Float Array");
				System.out.println(" Number of element store in array ");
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
			if (number == 3) {
				System.out.println("String Array");
				System.out.println(" Number of element store in array ");
				int size = scanner.nextInt();
				String[] array = new String[size];
				System.out.println("Enter the elements of the array: ");
				for (int i = 0; i < size; i++) {
					scanner.next();
					array[i] = scanner.nextLine();
				}
				System.out.println("Array elements are: ");
				for (int i = 0; i < size; i++) {
					System.out.println(array[i] + "  ,");
				}
			}
		}
	}
}

