import java.util.Scanner;

public class studentImportantDetials {
public static void main(String[] args) {
	Scanner scanner = new  Scanner(System.in);
	System.out.println("ENTER THE NUMBER OF STUDENTS :");
	int numberOfStudents = scanner.nextInt();
	int rollNo[] = new int [numberOfStudents];
	for (int i : rollNo) {
		System.out.println("Enter RollNo :");
		int rollNo1 = scanner.nextInt();
		rollNo [i]=rollNo1;
		
	}
}
}
