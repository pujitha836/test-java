package ExceptionHandling;

import java.util.Scanner;

class InvalidVoterIdException extends Exception {
	InvalidVoterIdException(String message) {
		super(message);
	}
}

class MinimumAgeException extends Exception {
	MinimumAgeException(String message) {
		super(message);
	}
}

public class CustomizeExceptionVoteEligibility {

	public static void main(String[] args) {
		InvalidVoterIdException ive = new InvalidVoterIdException("Voter id is invalid...");
		MinimumAgeException mae = new MinimumAgeException("To eligible for voting, Age is must gretaer than 17...");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter voter id");
		String vId = sc.nextLine();
		try {
			if (vId.length() < 6) {
				throw ive;
			}
			System.out.println("Voter id is valid ");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Enter age");
		int age = sc.nextInt();
		try {
			if (age < 18) {
				// throw new MinimumAgeException("Age is minimum");
				throw mae;
			}
			System.out.println("Congratulations you are eligible for voting..!!");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
