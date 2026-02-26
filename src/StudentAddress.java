
public class StudentAddress {

	String city ;
	String state ;
	int pincode ;
	
	public StudentAddress(String city, String state, int pincode) {
		super();
		this.city = city;
		this.state = state;
		this.pincode = pincode;
	}

	@Override
	public String toString() {
		return "StudentAddress [city=" + city + ", state=" + state + ", pincode=" + pincode + "]";
	}
	
	
	
	
}
