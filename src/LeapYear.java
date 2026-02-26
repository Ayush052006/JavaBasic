import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		System.out.println("Enter the year:");
		System.out.println("year:");
		int year = in.nextInt();
		if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
			System.out.println("LeapYear");
		} else {
			System.out.println("No Leap Year");
		}
		in.close();
	}

}
  