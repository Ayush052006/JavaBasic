import java.util.Scanner;

public class LeapYearProject {
	public static void countLeapYear(int L, int N) {
		int leapYear = 0;
		int noLeapYear = 0;

		for (int i = L; i <= N; i++) {
			if ((i % 4 == 0 && i % 100 != 0) || (i % 400 == 0)) {
				leapYear++;
			} else {
				noLeapYear++;
			}
		}
		System.out.println("leap year   : " + leapYear);
		System.out.println("no leap year: " + noLeapYear);

	}

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		while (true) {
			System.out.println("\nEnter 1 to find leap year:  \nEnter 2 to  find range of leap year:  ");
			int no = in.nextInt();

			if (no == 1) {
				System.out.println("Enter the year:");
				System.out.println("year:");
				int year = in.nextInt();
				if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
					System.out.println("LeapYear");
				} else {
					System.out.println("No Leap Year");
				}
			}

			if (no == 2) {
				System.out.println("Enter the starting year :");
				int L = in.nextInt();
				System.out.println("Enter the  ending year  :");
				int R = in.nextInt();

				countLeapYear(L, R);
				System.out.println("leap year  in range :");
				for (int i = L; i <= R; i++) {
					if ((i % 4 == 0 && i % 100 != 0) || (i % 400 == 0)) {
						System.out.print(i + " ");
					}

				}
				System.out.println("\nNo leap year  in range :");
				for (int i = L; i <= R; i++) {
					if (i % 100 == 0 && i % 400 != 0 || i % 4 != 0) {
						
							System.out.print(i + " ");
						
					}
				}
			}
		}
	}

}
