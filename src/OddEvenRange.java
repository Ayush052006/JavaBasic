import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class OddEvenRange {
	public static void main(String[] args) throws IOException {
		BufferedReader buff = new BufferedReader(new InputStreamReader(System.in));
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter starting number :");
		String start = buff.readLine();
		System.out.println("Enter last number");
		String end = buff.readLine();
		int num = Integer.valueOf(start);
		int no = Integer.valueOf(end);
		System.out.println("\nEven number in the range");
		for (int i = num; i <= no; i++) {
			if (i % 2 == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println("\nOdd numbers in the range:");

		for (int i = num; i <= no; i++) {
			if (i % 2 != 0) {
				System.out.print(i + " ");

			}

		}
	}
}
