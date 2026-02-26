import java.util.Scanner;

public class starFormation {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter number of rows:");
		int row = scanner.nextInt();
		System.out.println("Enter nymber of columns:");
		int col = scanner.nextInt();
		for (int i = 0; i < row; i++) {
			for (int j = 0; j <= i; j++) {
				int toPrint = i;
				System.out.print(++toPrint);
			}
			System.out.println();
		}

	}
}
