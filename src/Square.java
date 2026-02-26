import java.util.Scanner;

public class Square {
public static void main(String[] args) {
	Scanner scanner  = new Scanner(System.in);
	System.out.println("NUMBER OF ROWS :");
	int row = scanner.nextInt();
//	System.out.println("NUMBER OF COLUMNS :");
//	int columns = scanner.nextInt();
	for(int i=0; i<=row ; i++) {
		for (int j=0 ; j <=i ; j++) {
			System.out.print("*");
		}
		System.out.println();
		
	}
}
}
