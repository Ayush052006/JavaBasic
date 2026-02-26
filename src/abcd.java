import java.util.Scanner;

public class abcd {

//	public static void main(String[] args) {
//
//		System.out.println("enter no:");
//		Scanner scanner = new Scanner(System.in);
//		int i = scanner.nextInt();
//		if (i == 1) {
//			System.out.println("abcde");
//		} else if (i == 2) {
//			System.out.println("ayush");
//		} else {
//			System.out.println("xyz");
//		}
//	}
	private String name;
	private String age;
	private String classs;
	private String id;
	abcd() {
		super();
	}
	abcd(String name, String age, String classs, String id) {
		super();
		this.name = name;
		this.age = age;
		this.classs = classs;
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getClasss() {
		return classs;
	}
	public void setClasss(String classs) {
		this.classs = classs;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	
	
}
