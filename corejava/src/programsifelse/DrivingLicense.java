package programsifelse;

import java.util.Scanner;

public class DrivingLicense {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age to check whether you are eligible for driving vehicles or not in India..!!");
		int age = sc.nextInt();
		if (age >= 18) {
			System.out.println("Yes, your age " + age + " is elibile for driving!!");
		} else {
			System.out.println(
					"No your age is not eligible for driving, you must have atleast 18 years to be eligible..");
		}
	}

}
