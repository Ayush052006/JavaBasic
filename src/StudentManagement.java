import java.util.Scanner;

class Person {
	String Name;
	String Id;

	public Person(String name, String id) {
		super();
		this.Name = name;
		this.Id = id;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public String getId() {
		return Id;
	}

	public void setId(String id) {
		Id = id;
	}
}

class Student extends Person {
	String Course;
	String Address;

	public Student(String name, String id) {
		super(name, id);

	}

	public Student(String name, String id, String course, String address) {
		super(name, id);
		Course = course;
		Address = address;
	}

	public String getCourse() {
		return Course;
	}

	public void setCourse(String course) {
		Course = course;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	@Override
	public String toString() {
		return "Student [Course=" + Course + ", Address=" + Address + ", Name=" + Name + ", Id=" + Id + ", getCourse()="
				+ getCourse() + ", getAddress()=" + getAddress() + ", getName()=" + getName() + ", getId()=" + getId()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}

}

public class StudentManagement {
	public static void main(String[] args) {
		Student student = new Student(null, null, null, null);
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Name :");
		String name = scanner.nextLine();
		System.out.println("Enter Id :");
		String id = scanner.nextLine();
		System.out.println("Enter Course :");
		String course = scanner.nextLine();
		System.out.println("Enter Address :");
		String address = scanner.nextLine();
		student.setName(name);
		student.setId(id);
		student.setCourse(course);
		student.setAddress(address);

		String Name = student.getName();
		System.out.println(name);
		String Id = student.getId();
		System.out.println(id);
		String Course = student.getCourse();
		System.out.println(course);
		String Address = student.getAddress();
		System.out.println(address);
	}
}
