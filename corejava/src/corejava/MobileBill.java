package corejava;

import java.util.Scanner;

public class MobileBill {
	String mobileModel;
	int mobQuantity;
	double price;
	double delvCharge;
	double mobileCost;
	double finalBill;
	
	

	MobileBill(double price, int mobQuantity) {
		this.price = price;
		this.mobQuantity = mobQuantity;
		mobileCost = price * mobQuantity;
	}
	MobileBill(double price, int mobQuantity, double delvCharge){
		this(price,mobQuantity);
		this.delvCharge=delvCharge;
		finalBill=mobileCost+delvCharge;
	}
	void display() {
		System.out.println("Mobile Cost is:" +mobileCost);
		System.out.println("Final bill amount is: "+finalBill);
	}
	
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the mobile model: ");
		String mobileModel = sc.nextLine();
		System.out.println("Enter the mobile quantity: ");
		int mobQuantity = sc.nextInt();
		System.out.println("Enter the mobile price: ");
		double price = sc.nextDouble();
		System.out.println("Enter the mobile delivery charge: ");
		double delvCharge = sc.nextDouble();
		MobileBill m1 = new MobileBill(price, mobQuantity, delvCharge);
		m1.display();
		
	}

}
