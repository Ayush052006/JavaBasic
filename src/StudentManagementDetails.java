import java.util.Scanner;

public class StudentManagementDetails {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		STUDENTS students = new STUDENTS();
		courses C = new courses();

		System.out.println("Enter Name :");
		String name = scanner.nextLine();
		System.out.println("Enter Id :");
		String id = scanner.nextLine();
		System.out.println("Enter Address :");
		String address = scanner.nextLine();
		students.setName(name); 
		students.setId(id);
		students.setAddress(address);
		String Name = students.getName();
		System.out.println("Name     :" + name);
		String Id = students.getId();
		System.out.println("Id       :" + id);    
		String Address = students.getAddress();
		System.out.println("Address  :" + address);

		System.out.println("\n Course Details");
		System.out.println("Enter Course Name");
		String coursename = scanner.nextLine();
		System.out.println("Enter Course ID ");
		String courseid = scanner.nextLine();
		System.out.println("Enter Course Duration ");
		String courseduration = scanner.nextLine();
		System.out.println("Enter Course Fees ");
		String coursefee = scanner.nextLine();
		C.setCourseName(coursename);
		C.setCourseId(courseid);
		C.setCourseDuration(courseduration);
		C.setCourseFees(coursefee);

		students.setCourse(C);

		System.out.println("Student course details" + students.getCourse());

		C = students.getCourse();

		System.out.println("Student course Name       : " + C.getCourseName());
		System.out.println("Student course Id         : " + C.getCourseId());
		System.out.println("Student course Duration   : " + C.getCourseDuration());
		System.out.println("Student course Fee        : " + C.getCourseFees());

	}
}
