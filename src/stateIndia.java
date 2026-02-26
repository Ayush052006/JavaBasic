import java.util.Arrays;
import java.util.Scanner;

public class stateIndia {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String[] state = new String[28];
		while (true) {

			System.out.println(
					"Enter 1 to searching a state \n Enter 2 to inserting in state \n Enter 3 to  update the state \n Enter 4 to  print All state \n Enter 0 to exit\n");
			int no = scanner.nextInt();
			if (no == 0) {
				System.out.println("EXIT !!!");
				break;
			}
			if (no == 1) {
				boolean isstateFound = false;
				System.out.println("Enter the state you searching :");
				scanner.nextLine();
				String a = scanner.nextLine();
				for (int i = 0; i < state.length; i++) {
					if (a.equalsIgnoreCase(state[i])) {
						isstateFound = true;
						break;
					}
				}
				if (isstateFound) {
					System.out.println("State is found !!!");
				} else {
					System.out.println("State not found !!!");
				}
			}
			if (no == 2) {
				boolean isstateFound = false;
				System.out.println("Enter the state you inserting :");
				scanner.nextLine();
				String a = scanner.nextLine();
				for (int i = 0; i < state.length; i++) {
					if (a.equals(state[i])) {
						isstateFound = true;
						break;
					}
				}
				if (isstateFound) {
					System.out.println("State is found !!!");
				} else {
					for (int i = 0; i < state.length; i++) {
						if (state[i] == null) {
							state[i] = a;
							System.out.println(a + " inserted at index" + i + ".");
							break;
						}
					}
				}
			}
			if (no == 3) {
				System.out.println("Enter the state :");
				scanner.nextLine();
				String a = scanner.nextLine();
				boolean stateUpdated = false;
				for (int i = 0; i < state.length; i++) {
					if (state[i] != null && state[i].equalsIgnoreCase(a)) {
						System.out.println("Enter the new name for the state:");
						String newName = scanner.nextLine();
						state[i] = newName;
						System.out.println("State " + a + " updated to " + newName);
						stateUpdated = true;
					}
				}
				if (!stateUpdated) {
					System.out.println("State " + a + " not found to update.");
				}
			}
			if (no == 4) {
				for (String s : state) {
					System.out.println(s);
				}    

			}
		}

	}
}
