package corejava;

import java.util.Scanner;

public class ZoomCarRentals {
	static {
		System.out.println("Hii, Welcome to Zoom Car Rentals Family!!!---------");
		System.out.println("Our fixed daily rental fee is  1500");
		System.out.println("Our fixed insurance fee is 500");
		System.out.println();
	}

	static int fixedDailyRentalCost=1500;
	static int fixedInsuranceFee=500;
	int noOfDays;
	
	
	int fixedInsurance() {
		return 500;
	}
	
	int calTotalRentalCost(int fixedDailyRentalCost, int noOfDays, int fixedInsurance) {
		int totalCost=(noOfDays*fixedDailyRentalCost)+fixedInsurance;
		return totalCost;
	}
	
	void display(int totalCost) {
		System.out.println("Total rental cost of"+" "+noOfDays+" days is: "+totalCost);
		System.out.println();
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no of days you want to rent the car: ");
		int noOfDays=sc.nextInt();
		ZoomCarRentals c1=new ZoomCarRentals();
		//c1.noOfDays=sc.nextInt();
		c1.noOfDays=noOfDays;
		int Ins=c1.fixedInsurance();
		int fix=c1.calTotalRentalCost(fixedDailyRentalCost, noOfDays, Ins);
		c1.display(fix);

		
		
		System.out.println("Enter the no of days you want to rent the car: ");
		int noOfDay=sc.nextInt();
		ZoomCarRentals c2=new ZoomCarRentals();
		c2.noOfDays=noOfDay;
		int ins=c2.fixedInsurance();
		int Fix=c2.calTotalRentalCost(fixedDailyRentalCost, noOfDays, ins);
		c2.display(Fix);
	}

}
