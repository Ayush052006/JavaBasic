import java.util.Scanner;

public class tablePractice {
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.println("ENTER THE NUMBER :");
	int number = scanner.nextInt();
	for (int i=1;i<=10 ;i++) {
		System.out.println(number+" X "+i+ " = "+number*i);
	}
}
}
