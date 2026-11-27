package corejava;

import java.util.Scanner;

public class ATM {
	float depMoney;
	float wdMoney;
	long accNum;
	float balance;

	static {
		String bankName = "Kotak Mahindra Bank";
		System.out.println("Name of the bank:" + " " + bankName);
	}

	float deposit(float depMoney) {
		balance = depMoney + balance;
		return balance;
	}

	float withdraw(float wdMoney) {
		balance = balance - wdMoney;
		return balance;
	}

	float totalBalance() {
		return balance;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// ----------account1-------------
		ATM machine = new ATM();
		machine.accNum = 93471201l;
		machine.balance = 100000;
		System.out.println("");
		System.out.println("AccountNumber of the customer is: " + machine.accNum);
		System.out.println("Existing balance amount of " + "" + machine.accNum + " " + "accNum" + " " + "is: " + ""
				+ machine.balance);

		System.out.println("Money you want to deposit to the balance: ");
		float depMoney = sc.nextFloat();
		machine.deposit(depMoney);
		System.out.println("After completion of deposition, balance money in the account is: " + machine.balance);

		System.out.println("Money you want to withdram from the balance: ");
		float wdMoney = sc.nextFloat();
		machine.withdraw(wdMoney);
		System.out.println("After completion of withdrawing, balance money in the account is: " + machine.balance);
		float b = machine.totalBalance();
		System.out.println("Total balance amount in your account is: " + b);

		// ---------------account-2-------------
		ATM machine1 = new ATM();
		machine1.accNum = 83426758l;
		machine1.balance = 200000;
		System.out.println("");
		System.out.println("AccountNumber of the customer is: " + machine1.accNum);
		System.out.println("Existing balance amount of " + "" + machine1.accNum + " " + "accNum" + " " + "is: " + ""
				+ machine1.balance);

		System.out.println("Money you want to deposit to the balance: ");
		float depMone = sc.nextFloat();
		machine1.deposit(depMone);
		System.out.println("After completion of deposition, balance money in the account is: " + machine1.balance);

		System.out.println("Money you want to withdram from the balance: ");
		float wdMone = sc.nextFloat();
		machine1.withdraw(wdMone);
		System.out.println("After completion of withdrawing, balance money in the account is: " + machine1.balance);
		float bb = machine.totalBalance();
		System.out.println("Total balance amount in your account is: " + bb);

	}

}
