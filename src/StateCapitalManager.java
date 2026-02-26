import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StateCapitalManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, String> stateCapitalMap = new HashMap<>();

        while (true) {
            System.out.println("\n===== State-Capital Manager =====");
            System.out.println("1. Add State and Capital");
            System.out.println("2. Search for a State");
            System.out.println("3. Update a State's Capital");
            System.out.println("4. Display All Entries");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 0-4.");
                continue;
            }

            switch (choice) {
                case 0:
                    System.out.println("Thank you for using the State-Capital Manager!");
                    return;

                case 1:
                    System.out.print("Enter the state name: ");
                    String state = scanner.nextLine().trim();

                    if (stateCapitalMap.containsKey(state.toLowerCase())) {
                        System.out.println("State already exists!");
                    } else {
                        System.out.print("Enter the capital for " + state + ": ");
                        String capital = scanner.nextLine().trim();
                        stateCapitalMap.put(state.toLowerCase(), capital);
                        System.out.println("State and capital added successfully.");
                    }
                    break;

                case 2:
                    System.out.print("Enter the state to search: ");
                    String searchState = scanner.nextLine().trim();
                    String foundCapital = stateCapitalMap.get(searchState.toLowerCase());

                    if (foundCapital != null) {
                        System.out.println("Capital of " + searchState + " is: " + foundCapital);
                    } else {
                        System.out.println("State not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter the state to update: ");
                    String updateState = scanner.nextLine().trim();

                    if (stateCapitalMap.containsKey(updateState.toLowerCase())) {
                        System.out.print("Enter the new capital for " + updateState + ": ");
                        String newCapital = scanner.nextLine().trim();
                        stateCapitalMap.put(updateState.toLowerCase(), newCapital);
                        System.out.println("Capital updated successfully.");
                    } else {
                        System.out.println("State not found.");
                    }
                    break;

                case 4:
                    if (stateCapitalMap.isEmpty()) {
                        System.out.println("No entries found.");
                    } else {
                        System.out.println("List of States and Capitals:");
                        for (Map.Entry<String, String> entry : stateCapitalMap.entrySet()) {
                            System.out.println(capitalize(entry.getKey()) + " - " + entry.getValue());
                        }
                    }
                    break;

                default:
                    System.out.println("Invalid option. Please enter a number between 0 and 4.");
            }
        }
    }

    // Helper method to capitalize state name for display
    private static String capitalize(String text) {
        if (text == null || text.isEmpty()) return text;
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }
}


