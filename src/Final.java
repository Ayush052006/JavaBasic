import java.util.Scanner;

public class Final {
public static void main(String[] args) {
	Scanner scanner =  new Scanner (System.in);
	System.out.println("Enter the number :");
	int a = scanner.nextInt();
	int b =  scanner.nextInt();
	try {
		int c=a/b;
		System.out.println(c);
	}
	finally {
		System.out.println("exception !!!");
	}
}
}
