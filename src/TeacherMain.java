 import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class TeacherMain {

	public static void main(String[] args) throws IOException {
Scanner scanner = new Scanner(System.in);
		Teacher[] teachers = null;
//		InputStreamReader in = new InputStreamReader(System.in);
//		BufferedReader buff = new BufferedReader(in);
		BufferedReader buf = new BufferedReader(new InputStreamReader(System.in));

		while (true) {

			System.out.println(
					"Enter Choice:1 to create teacher entry\n2 to show all records\n3 to search records\n0 to exit");
			String choice = buf.readLine();
			if (choice.equals("0")) {
				System.out.println("Thanks!!!!!!!");
				break;
			} else if (choice.equals("1")) {
				System.out.println("Enter number of records you want to enter:");
				int size = Integer.parseInt(buf.readLine());
				teachers = new Teacher[size];

				for (int i = 0; i < teachers.length; i++) {

					System.out.println("Enter Id:");
					String id = buf.readLine();
					System.out.println("Enter name:");
					String name = buf.readLine();
					System.out.println("Enter qualification:");
					String qual = buf.readLine();

					Teacher teacher = new Teacher(id, name, qual);
					teachers[i] = teacher;
				}
			} else if (choice.equals("2")) {
				System.out.println("All Records are:");
				System.out.println("Teacher Id |\tTeacher Name|\tTeacher Qualification");

				for (int i = 0; i < teachers.length; i++) {
					Teacher teacher = teachers[i];
					System.out.println(
							teacher.getTeacherId() + " |\t" + teacher.getName() + " |\t" + teacher.getQualification());
				}
			} else if (choice.equals("3")) {
				System.out.println("Search by name or id : \n name press 1  \n Id press 2 :");
				int choose = scanner.nextInt();
				if(choose == 2) {
				System.out.println(" enter Id to search :");
				String Id = buf.readLine();
				boolean IdFound = Boolean.FALSE;
				for (int i = 0; i < teachers.length; i++) {
					Teacher teacher = teachers[i];
					if (Id.equals(teacher.getTeacherId())) {
						IdFound = Boolean.TRUE;
						break;
					}
				}
				if (IdFound) {
					System.out.println(Id + " FOUND  : ");
				} else {
					System.out.println(Id + " NOT FOUND");
				}}
				else if(choose ==1) {
				System.out.println(" enter name to search :");
				String name1 = buf.readLine();
				boolean nameFound = Boolean.FALSE;
				for (int i = 0; i < teachers.length; i++) {
					Teacher teacher = teachers[i];
					//teacher.getName(); 
					if (name1.equalsIgnoreCase(teacher.getName())) {
						nameFound = Boolean.TRUE;
						
						break;
					}
				}

				if (nameFound) {
					System.out.println(name1 + " FOUND  : ");
				} else {
					System.out.println(name1 + " NOT FOUND");
				}}
				else {
					System.out.println("WRONG  INPUT !!!");
				}
				
			}

		}
	}
}
