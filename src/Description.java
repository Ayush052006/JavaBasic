
class Parent {
	int v1 = 10;
	int v2 = 20;

	public void m1() {
		System.out.println("Class Parent method m1");

	}

	public void m2() {
		System.out.println("Class Parent method m2");

	}
}

class Child extends Parent {
	int v3 = 30;

	public void m2() {
		System.out.println("Class Child method m2");

	}

	public void m3() {
		System.out.println("Class Child method m3");

	}

}

public class Description {
	public static void main(String[] args) {
		Parent parent = new Child();
//		parent.m1();
//		parent.m2();
//		
//		
		Child c = new Child();

//		System.out.println(parent.m1);
//		System.out.println(parent.m2);

		Parent parent2 = new Child();
//		System.out.println(parent2.m1);
//		System.out.println(parent2.m2);

		Child child = new Child();
//		System.out.println(child.m1);
//		System.out.println(child.m2);
//		System.out.println(child.m3);

	}
}
/*
 * Inheritence + Polymorphism +
 * 
 * Create class P, method m1(), m2(), v1 and v2; Create class C, Inherit
 * P,,..... m3() and m3(name), v3, Override method m2()
 * 
 * 
 * Create class M ,main method P p = new P() P p = new C() C c = new C()
 * 
 * 
 */