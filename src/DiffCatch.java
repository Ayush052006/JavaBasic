
public class DiffCatch {
	@SuppressWarnings("null")
	public static void main(String[] args) {

		try {
			System.out.println("exception handling");

			try {
				int a = 10 / 0;
				System.out.println(a);
			}

			catch (ArithmeticException e) {
				System.out.println("Caught ArithmeticException: " + e);
			}

			try {
				String b = null;
				System.out.println(b.length());
			}

			catch (NullPointerException e) {
				System.out.println("Caught NullPointerException: " + e);   
			}
		}
 
		catch (Exception e) {
			System.out.println("all exception :");
		}

		finally {
			System.out.println("exception");
		}
	}
}
