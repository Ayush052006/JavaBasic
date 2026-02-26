import java.util.Scanner;

public class StateCaptial {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number of state :");
		int abc = scanner.nextInt();
		System.out.println("Number of States  :" + abc);
		String[] stateCapital = new String[abc];

		while (true) {
			System.out.println(
					"\nEnter 1 to inserting in state\nEnter 2 to searching a state \nEnter 3 to  update the state \nEnter 4 to  print All state \nEnter 0 to exit\n");
			int no = scanner.nextInt();
			if (no == 0) {
				System.out.println("THANK YOU!!!");
				break;
			}

			if (no == 1) {
				System.out.println(" Inserting the State ans capital :");
				boolean StateCapitalsfound = false;
				System.out.println("Enter the state and capital of state :");
				scanner.nextLine();
				String a = scanner.nextLine();
				for (int i = 0; i < stateCapital.length; i++) {
					if (a.equalsIgnoreCase(stateCapital[i])) {
						StateCapitalsfound = true;
						break;
					}
				}
				if (StateCapitalsfound) {
					System.out.println("StateCapital is found !!!");
				} else {
					for (int i = 0; i < stateCapital.length; i++) {
						if (stateCapital[i] == null) {
							stateCapital[i] = a;
							System.out.println(a + " inserted at index" + i + ".");
							break;
						}
					}
				}
			}

			if (no == 2) {
				System.out.println("seaching of state and capital :");
				boolean isstatefound = false;
				System.out.println("Enter the state and capital search :");
				scanner.nextLine();
				String a = scanner.nextLine();
				for (int i = 0; i < stateCapital.length; i++) {
					if (a.equalsIgnoreCase(stateCapital[i])) {
						isstatefound = true;
						break;
					}
				}
				if (isstatefound) {
					System.out.println("StateCapital is found !!!");
				} else {
					System.out.println("StateCapital not found !!!");
				}
			}

			if (no == 3) {
				System.out.println("Update the state and capital :");
				System.out.println("Enter the state and capital :");
				scanner.nextLine();
				String a = scanner.nextLine();
				boolean stateUpdated = false;
				for (int i = 0; i < stateCapital.length; i++) {
					if (stateCapital[i] != null && stateCapital[i].equalsIgnoreCase(a)) {
						System.out.println("Enter the new name for the state and capital:");
						String newName = scanner.nextLine();
						stateCapital[i] = newName;
						System.out.println("StateCapital " + a + " updated to " + newName);
						stateUpdated = true;
					}
				}
				if (!stateUpdated) {
					System.out.println("StateCapital " + a + " not found to update.");
				}
			}

			if (no == 4) {
				System.out.println("print all state and capital :");
				for (String sc : stateCapital) {
					System.out.println(sc);
				}
			}
		}
	}
}
