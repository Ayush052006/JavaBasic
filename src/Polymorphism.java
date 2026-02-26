
class Sum {

	public void sum(int a, int b) {
		System.out.println(a + b);
	}

	public void sum(int a, int b, int c) {
		System.out.println(a + b + c);
	}

	public void sum(float a, float b) {
		System.out.println(a + b);
	}

}

class vehicle {
	void ABC() {
		System.out.println("hello");
	}
}

class car extends vehicle {
	void ABC() {
		System.out.println("welcome");
	}
}

public class Polymorphism {
	public static void main(String[] args) {
//		System.out.println("hey");
//		vehicle p;
//		p = new car();
//		p.ABC();
		
		
	 	Sum sum = new Sum();
		
		byte b1 = 30;
		byte b2 = 40;
		
		sum.sum(b1, b2);

	}
}