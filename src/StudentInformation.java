import java.util.Scanner;

public class StudentInformation {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter city");
		String city = scanner.nextLine();
		System.out.println("state");
		String state = scanner.nextLine();
		// scanner.nextInt();
		System.out.println("pincode");
		int pincode = scanner.nextInt();
		scanner.nextLine();

		System.out.println("name");
		String name = scanner.nextLine();
		System.out.println("id");
		String id = scanner.nextLine();
		// scanner.nextInt();
		System.out.println("age");
		int age = scanner.nextInt();

		StudentAddress address = new StudentAddress(city, state, pincode);
		StudentDetails details = new StudentDetails(name, id, age, address);
		System.out.println(details);

	}

}
