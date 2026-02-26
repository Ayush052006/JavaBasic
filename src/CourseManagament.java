import java.util.Scanner;
public class CourseManagament {
	public static void main(String[]args) {
		
		Course c = new Course();
		Scanner in =new Scanner(System.in); 

		System.out.println("Enter Course Name:");
         c.NameOfCouse=in.nextLine();
		System.out.println("Enter RollNo:");
         c.RollNO =in.nextLong();
		System.out.println("Enter Fees of Course(Rupees) :");
		c.FeesOfCouse = in.nextInt();
		System.out.println("Duration of (in year) :");
		c.DurationOfCourse = in.nextInt();
		
	}

}
