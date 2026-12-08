package ExceptionHandling;

import java.util.Scanner;

class InsufficientAmountException extends Exception {
	public InsufficientAmountException(String message) {
		super(message);
	}
}

class DrivingTestNotQualifiedException extends Exception {
	public DrivingTestNotQualifiedException(String message) {
		super(message);
	}
}

class InvalidAgeForRegistratonException extends Exception {
	public InvalidAgeForRegistratonException(String message) {
		super(message);
	}
}

class InvalidLicenseNumberException extends Exception {
	public InvalidLicenseNumberException(String message) {
		super(message);
	}
}

public class VehicleRegistration {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean isReg = true;
		System.out.println("-----------Welcome to Vehicle Registration----------");

		System.out.println("Enter age:");
		int customerAge = sc.nextInt();
		try {
			if (customerAge < 18) {
				throw new InvalidAgeForRegistratonException(
						"Your age is invalid (or) ineligible for registration, check once..");
			}
			System.out.println("Your age is valid for registration...");
		} catch (InvalidAgeForRegistratonException e) {
			System.out.println(e.getMessage());
			isReg = false;
		}
		sc.nextLine();

		System.out.println("Enter LicenseNumber: ");
		String licenseNumber = sc.nextLine();

		try {
			if (licenseNumber.length() < 8) {
				throw new InvalidLicenseNumberException("Your licence number is invalid, check once...");
			}
			System.out.println("Your License number is valid..");

		} catch (Exception e) {
			System.out.println(e.getMessage());
			isReg = false;
		}

		System.out.println("Enter Yes (or) No whether you qualified driving test (or) not..");
		String isDriveTestQualified = sc.nextLine();
		// sc.nextLine();
		try {
			if (isDriveTestQualified.equalsIgnoreCase("no")) {
				throw new DrivingTestNotQualifiedException(
						"You are ineligible for registration because you are yet to qualify the test..");
			}
			System.out.println("you are qualified in driving test so, you are eligible for registration..");
		} catch (DrivingTestNotQualifiedException e) {
			System.out.println(e.getMessage());
			isReg = false;
		}
		System.out.println("Enter amount");
		double amount = sc.nextDouble();
		try {
			if (amount < 1500) {
				throw new InsufficientAmountException("Insufficient amount for registration process..");
			}
			System.out.println("Your amount is sufficient for registration process");
		} catch (InsufficientAmountException e) {
			System.out.println(e.getMessage());
			isReg = false;
		}
		if (isReg) {
			System.out.println("You are successfully registered, congratulations...!!");
		} else {
			System.out.println("Incomplete registration, please check all fields.....");
		}
		System.out.println("Thank you...");

	}

}
