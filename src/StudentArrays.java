import java.util.Scanner;

public class StudentArrays {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size :");
		int size = sc.nextInt();
		String[] array = new String[size];
		sc.nextLine();
		for (int i = 0; i < size; i++) {
			System.out.println("Enter the name of student :");
			array[i] = sc.nextLine();

		}
		System.out.println("Array Students are: ");
		for (int i = 0; i < size; i++) {
			System.out.print(array[i] + " , ");
		}
	}
}
