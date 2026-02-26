import java.util.Scanner;

class First {

	public void A() {
		System.out.println("hello");
	}

	public void B() {
		System.out.println("hey");
	}

}

class Second extends First {
	public void B() {
		System.out.println("welcome");
	}

	public void C() {
		System.out.println("bye");
	}

}

public class abc {
public static void main(String[] args) {
	First first = new First();

	first.A();
	first.B();
	 First first1 = new Second();
	 first1.A();
	 first1.B();
Second second = new Second();
second.A();
second.B();
second.C();
}
}
