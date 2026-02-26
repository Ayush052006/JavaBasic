
import java.util.Arrays;
import java.util.Scanner;

public class StateOfIndia {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println(" No of state : ");
		int size = scanner.nextInt();
		scanner.nextLine ();
		
		String[] array = new String[size];
		System.out.println("Enter the state: ");
		for (int i = 0; i < size; i++) {
			array[i] = scanner.nextLine();
		}
		System.out.println("State are: ");
		for (int i = 0; i < size; i++) {
			Arrays.sort(array);
			System.out.println(array[i]);
		}
	}
}
