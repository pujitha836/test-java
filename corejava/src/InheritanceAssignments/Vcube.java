package InheritanceAssignments;

import java.util.Scanner;

class Device {
	private String brand;
	private double price;

	void setBrand(String brand) {
		this.brand = brand;
	}

	String getBrand() {
		return brand;
	}

	void setPrice(double price) {
		this.price = price;
	}

	double getPrice() {
		return price;
	}

	void displayDetails() {
		System.out.println("Brand is: " + brand);
		System.out.println("Price is: " + price);
	}
}

class Laptop extends Device {
	int ram;
	String processor;

	void CunIDE() {
		System.out.println("CunIDE method called");
	}

	void compileCode() {
		System.out.println("Compile code method called");
	}

	@Override
	void displayDetails() {
		System.out.println("Laptop rma is: " + ram);
		System.out.println("Laptop processor: " + processor);
	}
}

class Mobile extends Device {
	String camera;
	int battery;

	void makeCall() {
		System.out.println("Make call method called");
	}

	void takePhoto() {
		System.out.println("Take photo method called");
	}

	@Override
	void displayDetails() {
		System.out.println("Mobile Camera: " + camera);
		System.out.println("Mobile Battery: " + battery);
	}
}

public class Vcube {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Device d = new Device();
		Laptop l = new Laptop();
		Mobile m=new Mobile();
		System.out.println("Brand is: ");
		d.setBrand(sc.nextLine());
		System.out.println("Price is: ");
		d.setPrice(sc.nextDouble());
		d.displayDetails();
		System.out.println();
		
		l.CunIDE();
		l.compileCode();
		System.out.println("Enter ram: ");
		l.ram=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter processor: ");
		l.processor=sc.nextLine();
		l.displayDetails();
		System.out.println();
		
		m.makeCall();
		m.takePhoto();
		System.out.println("Enter camera: ");
		m.camera=sc.nextLine();
		System.out.println("Battery is: ");
		m.battery=sc.nextInt();
		m.displayDetails();

	}

}
