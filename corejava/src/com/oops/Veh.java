package com.oops;

import java.util.Scanner;

class Vehicle {

	private String vehNum;
	private String brand;
	private int rentPerDay;

	void setVehNum(String vehNum) {
		this.vehNum = vehNum;
	}

	String getVehNum() {
		return vehNum;
	}

	void setBrand(String brand) {
		this.brand = brand;
	}

	String getBrand() {
		return brand;
	}

	void setRentPerDay(int rentPerDay) {
		this.rentPerDay = rentPerDay;
	}

	int getRentPerDay() {
		return rentPerDay;
	}

	int calculateRent(int days) {
		return rentPerDay * days;
	}
}

class Car extends Vehicle {

	@Override
	int calculateRent(int days) {
		return getRentPerDay() * days*5;
	}

}

class Bike extends Vehicle {

	@Override
	int calculateRent(int days) {
		return getRentPerDay() * days;
	}
}

class Veh {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Vehicle v;
		System.out.println("---------------Vehicle Details-----------------");
		System.out.println("1. Car");
		System.out.println("2. Bike");
		System.out.println("Select vehicle as per choice numbers");
		int choice = sc.nextInt();
		sc.nextLine();
		if (choice == 1) {
			v = new Car();
		} else if (choice == 2) {
			v = new Bike();
		} else {
			System.out.println("Invalid choice re-check once");
			return;
		}
		System.out.println("Enter Vehicle NUmber:");
		v.setVehNum(sc.nextLine());

		System.out.println("Enter Vehicle Brand:");
		v.setBrand(sc.nextLine());

		System.out.println("Enter Rent Per Day:");
		v.setRentPerDay(sc.nextInt());

		System.out.println("Enter Number of Rental Days:");
		int days = sc.nextInt();

		System.out.println("\n---------- Vehicle Information ----------");

		System.out.println("Vehicle Number: " + v.getVehNum());
		System.out.println("Vehicle Brand: " + v.getBrand());
		System.out.println("Rent Per Day: " + v.getRentPerDay());
		System.out.println("Rental Days: " + days);

		System.out.println("Total Rental Amount: " + v.calculateRent(days));
	}
}
