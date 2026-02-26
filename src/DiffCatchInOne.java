
public class DiffCatchInOne {
public static void main(String[] args) {
	 try {

        
         int a = 10 / 0;
         System.out.println(a);
        
         String s = null;
         System.out.println(s.length());
         
     }
     catch (ArithmeticException e) {
         System.out.println(
             "Caught ArithmeticException: " + e);
     }
     catch (NullPointerException e) {
         System.out.println(
             "Caught NullPointerException: " + e);
     }
	 finally {
		 System.out.println("diiffernt catch is used ");
	 }
}
}
