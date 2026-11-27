package ExceptionHandling;

public class Assignment1 {

	public static void main(String[] args) {
		try {
			int marks[] = { 10, 20, 30, 40 };
			int sum = 0;
			try {
				System.out.println(marks[5]);
			} catch (ArrayIndexOutOfBoundsException a) {
				System.out.println("ArrayIndexOutOfBoundsException");
			}
			for (int i = 0; i < marks.length; i++) {
				sum = sum + marks[i];
			}
			double avg = sum / 0;
			System.out.println(avg);
		} catch (ArithmeticException e) {
			System.out.println("ArithmeticException");
		}
		try {
			String s = "pujitha";
			try {
				s = null;
				System.out.println(s);
			} catch (Exception e) {

				System.out.println("Hi");
			}
			System.out.println(s.charAt(8));

		} catch (NullPointerException n) {
			System.out.println("NullPointerException");
		}

		try {
			String s = "pujitha";
			System.out.println(s.charAt(8));
		} catch (StringIndexOutOfBoundsException S) {
			System.out.println("StringIndexOutOfBoundsException");
		}

	}

}
