
public class Grade {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int Marks =98;
if(Marks<=100 && Marks>=90) {
	System.out.println("GRADE O ");
}
else if (Marks <=89 && Marks>=80) {
	System.out.println("GRADE A");
}
else if (Marks <=79 && Marks>=70) {
	System.out.println("GRADE B");
}
else if (Marks <= 69 && Marks >=60) {
	System.out.println("GRADE C");
}
else if (Marks <=59 && Marks>=50) {
	System.out.println("GRADE D");
}
else if (Marks <=49 && Marks>=33) {
    System.out.println("GRADE E");
}
else if (Marks <=32 && Marks>=0) {
	System.out.println("GRADE F");
}
else {
	System.out.println("WRONG ENTER");
}
}

}
