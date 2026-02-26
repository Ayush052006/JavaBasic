
public class StudentDetails {
	String name;
	String id;
	int age;
	StudentAddress address;

	public StudentDetails(String name, String id, int age, StudentAddress address) {
		super();
		this.name = name;
		this.id = id;
		this.age = age;
		this.address = address;
	}

	@Override
	public String toString() {
		return "StudentDetails [name=" + name + ", id=" + id + ", age=" + age + ", address=" + address + "]";
	}
}