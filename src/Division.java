import java.util.Scanner;

public class Division {      
	public static void main(String[] args) {
		int x;
		System.out.println("ENTER THE VALUE OF A  AND B :");
		Scanner in = new Scanner(System.in);
		int A = in.nextInt();
		int B = in.nextInt();
		try {
			x = A / B;
			System.out.println(x);
		} catch (Exception e) {
			System.out.print("Arithimatice exception !!!");
		}
		finally {
			System.out.println("division*");
		}
	}

}
