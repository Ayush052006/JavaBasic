import java.util.Scanner;

public class StudentArray {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		StudentName(scanner);
	}

	private static void StudentName(Scanner scanner) {
		System.out.println("Enter the number of student to store in the array: ");
		int size = scanner.nextInt();
		String[] array = new String[size];
		scanner.nextLine();

		for (int i = 0; i < size; i++) {
			System.out.println("Enter Name of student !!! ");
			array[i] = scanner.nextLine();
			System.out.println("Enter roll no :");
			array[i] = scanner.nextLine();
			System.out.println("Enter course :");
			array[i] = scanner.nextLine();
			System.out.println("Enter class :");
			array[i] = scanner.nextLine();
		}
		System.out.println("students are : ");
		for (int i = 0; i < size; i++) {
			System.out.println(array[i]);
		}
	}
}
