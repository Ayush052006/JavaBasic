import java.util.Scanner;

public class starNumber {
	public static void main(String[] args) {
	Scanner scanner =new Scanner(System.in);
	System.out.println("ENTER THE NUMBER OF ROWS :");
	int rows = scanner.nextInt();
	for (int m=rows; m>=1; m--)
	{
		for (int n=1; n<=(m * 2) -1; n++)
		{
		System.out.print(m);
		}
		System.out.println();
	for (int p= rows; p>=m; p--)
		{
System.out.print(" ");
	}}}}

