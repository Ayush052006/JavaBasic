import java.util.Scanner;

public class TeacherMainClass {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Teacher[] TeachersMain = null;
		while (true) {
			System.out.println(
					"Enter Choice:1 to create teacher entry\n2 to show all records\n3 to search records\n0 to exit");
			int choice = scanner.nextInt();
			if (choice == 0) {
				System.out.println("EXIT !!!");
				break;
			}
			if (choice == 1) {
				System.out.println("ENTER NO OF ENTRY :");
				int size = scanner.nextInt();
				scanner.nextLine();
				TeachersMain = new Teacher[size];

				for (int i = 0; i < TeachersMain.length; i++) {
					System.out.println("ENTER ID :");
					String Id = scanner.nextLine();
					System.out.println("ENTER NAME :");
					String Name = scanner.nextLine();
					System.out.println("ENTER QULIFICATION :");
					String Quilification = scanner.nextLine();
					Teacher teacher = new Teacher(Id, Name, Quilification);
					TeachersMain[i] = teacher;
				}

			}
			if (choice == 2) {
				System.out.println("ALL  RECORDS :");
				for (int i = 0; i < TeachersMain.length; i++) {
					Teacher teacher = TeachersMain[i];
					System.out.println(
							teacher.getName() + "\t " + teacher.getTeacherId() + "\t" + teacher.getQualification());

				}

			}
			if (choice == 3) {
				System.out.println("Search by name or id : \\n name press 1  \\n Id press 2 :");
				int Choose = scanner.nextInt();
				if(Choose == 1 ) {
				System.out.println(" enter name to search :");
				scanner.nextLine();
				String name1 =scanner.nextLine();
				boolean nameFound = Boolean.FALSE;
				for (int i = 0; i < TeachersMain.length; i++) {
					Teacher teacher = TeachersMain[i];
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
				else if (Choose == 2) {
					System.out.println(" enter Id to search :");
					scanner.nextLine();
					String Id =scanner.nextLine();
					boolean nameFound = Boolean.FALSE;
					for (int i = 0; i < TeachersMain.length; i++) {
						Teacher teacher = TeachersMain[i];
						if (Id.equals(teacher.getTeacherId())) {
							nameFound = Boolean.TRUE;
							
							break;
						}
					}

					if (nameFound) {
						System.out.println(Id + " FOUND  : ");
					} else {
						System.out.println(Id + " NOT FOUND");
					}}
				else {
					System.out.println("wrong  input .");
				}
				}
			
		}
	}
}
