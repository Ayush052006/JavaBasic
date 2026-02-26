import java.util.Scanner;

public class FindNameArray {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String[] nameArray = null;

		while (Boolean.TRUE) {
			System.out.println("Enter choice:\n1 to enter Data\n2 to view all records\n3to search record\n0to exit");
			int choice = scanner.nextInt();

			if (choice == 1) {
				System.out.println("Number of Entry :");
				int size = scanner.nextInt();
				scanner.nextLine();

				nameArray = new String[size];
				for (int i = 0; i < nameArray.length; i++) {
					System.out.println(" Enter name:");
					String name = scanner.nextLine();
					nameArray[i] = name;
				}
			} else if (choice == 2) {
				System.out.println("All arrays");
				for (String userName : nameArray) {
					System.out.println(userName);
				}
			} else if (choice == 3) {
				System.out.println(" enter name to search :");
				scanner.nextLine();
				String name2 = scanner.nextLine();
				boolean isElementFound = Boolean.FALSE;
				int elementIndex = -1;
				for (int i = 0; i < nameArray.length; i++) {
					if (name2.equals(nameArray[i])) {
						isElementFound = Boolean.TRUE;
						elementIndex = i;
						break;
					}
				}

				if (isElementFound) {
					System.out.println(name2 + " FOUND at index : " + elementIndex);
				} else {
					System.out.println(name2 + " NOT FOUND");
				}
			} else if (choice == 0) {
				System.out.println("EXIT !!!");
				break;
			} else {
				System.out.println("###  WRONG ENTRY  ###");
			}
		}
	}
}
