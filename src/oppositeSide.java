import java.util.Scanner;

public class oppositeSide {
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.println("ENTER NUMBER OF ROWS :");
	int row = scanner.nextInt();
	
	for (int i=0 ; i <= row ;i++) {
		for (int j=row ; j>=i ; j--) {
			System.out.print("*");
		}System.out.println();
	}
}
}
