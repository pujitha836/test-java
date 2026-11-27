package corejavacasestudies;

public class BankAccountSBI {
	long accNumber;
	String cusName;
	double balance;
	double intRate;
	

	double deposite(double amount) {
		balance = balance + amount;
		return balance;
	}

	double withdraw(double amount) {
		balance = balance - amount;
		return balance;
	}

	void transfer(BankAccountSBI c2, double amount) {
		balance=balance-amount;
		c2.balance=c2.balance+amount;
	}
	double calInterest(double intRate) {
		double interest = ((balance * intRate) / 100);
		return interest;
	}

	public static void main(String[] args) {
		BankAccountSBI c1 = new BankAccountSBI();
		c1.accNumber=12345678l;
		System.out.println("Customer-1 Account number: "+c1.accNumber);
		c1.cusName="Pujitha";
		System.out.println("Customer-1 Name: "+c1.cusName);
		c1.balance = 100000;
		System.out.println("Existing balance amount is: "+c1.balance);
		System.out.println("Balance amount after deposit: "+c1.deposite(20000));
		System.out.println("Balance amount after withdraw: "+c1.withdraw(10000));
		System.out.println();
		
		BankAccountSBI c2 = new BankAccountSBI();
		c2.accNumber=846392536l;
		System.out.println("Customer-2 Account number: "+c2.accNumber);
		c2.cusName="Yamini";
		System.out.println("Customer-2 Name: "+c2.cusName);
		c2.balance = 200000;
		System.out.println("Existing balance amount is: "+c2.balance);
		System.out.println("Balance amount after deposit: "+c2.deposite(30000));
		System.out.println("Balance amount after withdraw: "+c2.withdraw(20000));
		System.out.println();
		
		c1.transfer(c2, 20000);
		System.out.println("C1 Balance after transfer: "+c1.balance);
		System.out.println("C1 interest rate :"+c1.calInterest(2));
		System.out.println("C2 Balance after receving amount from C1: "+c2.balance);
		System.out.println("C2 interest rate :"+c2.calInterest(3 ));		
	} 

}
