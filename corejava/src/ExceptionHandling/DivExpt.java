package ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class DivExpt {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter value of 'a': ");
			int a = sc.nextInt();
			System.out.println("Enter value of 'b': ");
			int b = sc.nextInt();
			try {
				System.out.println("Division of a & b is: " + (a / b));
			} catch (ArithmeticException ex) {
				System.out.println("Something went wrong" + ex);
			}
		} catch (InputMismatchException e) {
			System.out.println("Input error");
		}
	}
}
