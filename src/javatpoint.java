import java.util.Scanner;
import java.util.Arrays;
public class javatpoint {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number of element in array :");
		int a = scanner.nextInt();
		scanner.nextLine();
		String[] abc = new String[a];
		System.out.println("Enter the string array :");
		for (int i = 0; i < a; i++) {
			abc[i] = scanner.nextLine();
		}
		System.out.println("Element in array are:");
		for (int i = 0; i < a; i++) {
			System.out.print(abc[i] + " , ");
		}
		Arrays.sort(abc);
		System.out.println("\nSorting Arrays :" +Arrays.toString(abc));
		System.out.println("Total no of element :"  + abc.length);
		
	}
}
//import java.util.Scanner;
//
//public class javatpoint {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Enter the number of elements in array:");
//        int a = scanner.nextInt();
//        scanner.nextLine(); // consume leftover newline
//
//        String[] abc = new String[a];
//        System.out.println("Enter the string array:");
//        for (int i = 0; i < a; i++) {
//            abc[i] = scanner.nextLine();
//        }
//
//        System.out.println("Elements in array are:");
//        for (int i = 0; i < a; i++) {
//            System.out.println(abc[i] + " , ");
//        }
//    }
//}
