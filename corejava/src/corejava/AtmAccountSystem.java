package corejava;

public class AtmAccountSystem {

	String cusName;
	int accNum;
	float balance;
	String status;
	static int accNo=101;

	void customerDetails() {
		System.out.println("Customer Name: "+cusName);
		System.out.println("Account Number: "+accNum);
		System.out.println("Account Balance: "+balance);
		System.out.println("Customer Status: "+status);
	}
	
	AtmAccountSystem()
	{
		accNum=accNo;
		accNo++;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AtmAccountSystem c1 = new AtmAccountSystem();
		c1.cusName="Jyothi";
		//c1.accNum=accNo++;
		c1.balance=20000;
		c1.status="Active account";
		System.out.println("-----------------Customer-1 details-->>");
		c1.customerDetails();
		System.out.println("");
		
		AtmAccountSystem c2 = new AtmAccountSystem();
		c2.cusName="Hari";
		//c2.accNum=accNo++;
		c2.balance=25000;
		c2.status="Active account with pending";
		System.out.println("-----------------Customer-2 details-->>");
		c2.customerDetails();
		System.out.println("");
		
		AtmAccountSystem c3 = new AtmAccountSystem();
		c3.cusName="Yamini";
		//c3.accNum=accNo++;
		c3.balance=20000;
		c3.status="Active account with negative amount";
		System.out.println("-----------------Customer-3 details-->>");
		c3.customerDetails();
		System.out.println("");

	}

}
