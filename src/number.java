import java.util.Scanner;

public class number {
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.println("ENTER NO OF ROWS :");
	int rows =scanner.nextInt();
	for ( int i =1 ; i<= rows; i++) {
		for(int j=1 ;j<=i ; j++) {
			System.out.print(i);
		}
		System.out.println();
	}
}
}
