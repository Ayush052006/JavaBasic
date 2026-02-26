public class NullPointer {

	public static void main(String[] args) {
		String s = null;

		// Use Optional to avoid NullPointerException and handle the absent case explicitly.
		// Note: ifPresentOrElse requires Java 9+. If you're on Java 8, use ifPresent + orElse.
		java.util.Optional.ofNullable(s) //
				.map(String::length) //
				.ifPresentOrElse( //
						len -> System.out.println(len), //
						() -> System.out.println("null pointer !!!") //
				);
	}

}