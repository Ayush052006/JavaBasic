import java.util.Scanner;

public class Rectangle {
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	System.out.println("ENTER NUMBER OF ROWS :");
	int rows = scanner.nextInt();
	for (int m=rows-1; m>=1; m--)
	{
		for (int n=rows; n>=m ; n--)
		{
		System.out.print("");
		}
	for (int p= 1; p<=(m * 2) -1; p++)
	{
System.out.print("*");
	}
	System.out.println();
	}
}
}
    