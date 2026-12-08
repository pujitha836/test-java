package ATMApplicationOopsPOC;

import java.util.Scanner;

public class ATMImp implements ATMApplication {

	ATMEncap e;

	ATMImp(ATMEncap e) {
		this.e = e;
	}

	public void deposite() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the amount you want to deposite...");
		double amount = sc.nextDouble();
		if (amount > 0) {
			e.setBalance(e.getBalance() + amount);
			System.out.println("Total balance after deposition: " + e.getBalance());
		} else {
			System.out.println("Insufficient balance (or) invalid amount, please check once...");
		}
	}

	public void withDraw() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the amount you want to withdraw...");
		System.out.println("Note:--- The amount that you want to withdraw must less-than the existing balance");
		double amount = sc.nextDouble();
		if (amount > 0 && amount < e.getBalance()) {
			e.setBalance(e.getBalance() - amount);
			System.out.println("Total balance after deposition: " + e.getBalance());
		} else {
			System.out.println("Insufficient balance (or) invalid amount, please check once...");
		}

	}

	public void checkBalance() {
		System.out.println(e.getAccHolderName());
		System.out.println(e.getAccNumber());
		System.out.println(e.getBalance());
	}

	public void changePin() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the new pin--");
		String newPin=sc.nextLine();
		e.setPin(newPin);
		System.out.println("The changed new pin: "+e.getPin());
	}
}
