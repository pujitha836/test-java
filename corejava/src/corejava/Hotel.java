package corejava;

import java.util.Scanner;

public class Hotel {
	String roomType;
	int noOfDays;
	double roomPrice;
	double foodCharges;
	double roomCost;
	double finalBill;

	Hotel() {
		this("unknow");
		roomCost = (roomPrice * noOfDays);
		finalBill=(roomCost+foodCharges);
	}

	Hotel(String roomType) {
		this(roomType, 0);
	}

	Hotel(String roomType, int noOfDays) {
		this(roomType, noOfDays, 0);
	}

	Hotel(String roomType, int noOfDays, double roomPrice) {
		this(roomType, noOfDays, roomPrice, 0);
	}

	Hotel(String roomType, int noOfDays, double roomPrice, double foodCharges) {
		this.roomType = roomType;
		this.noOfDays = noOfDays;
		this.roomPrice = roomPrice;
		this.foodCharges = foodCharges;
		

	}
	void display() {
		System.out.println("Room type: "+roomType);
		System.out.println("Room price: "+roomPrice);
		System.out.println("Number of days staying: "+noOfDays);
		System.out.println("Room Cost: "+roomCost);
		System.out.println("");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the room type: ");
		String roomType = sc.nextLine();
		System.out.println("Enter the number of days want to stay: ");
		int noOfDays = sc.nextInt();
		System.out.println("");
		Hotel c1 = new Hotel();
		
	}

}
