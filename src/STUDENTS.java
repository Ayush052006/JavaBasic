
public class STUDENTS extends PERSON {
	String Address;
	courses course;

	public STUDENTS() {
	}

	public STUDENTS(String name, String id) {
		super(name, id);
	}

	public STUDENTS(String name, String id, String address) {
		super(name, id);
		Address = address;
	}

	public String getAddress() {
		return Address;
	}

	public courses getCourse() {
		return course;
	}

	public void setCourse(courses course) {
		this.course = course;
	}

	public void setAddress(String address) {
		Address = address;
	}

	@Override
	public String toString() {
		return "STUDENTS [Address=" + Address + ", Name=" + Name + ", Id=" + Id + ", getAddress()=" + getAddress()
				+ ", getName()=" + getName() + ", getId()=" + getId() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

}
