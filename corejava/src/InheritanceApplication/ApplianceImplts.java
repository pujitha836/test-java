package InheritanceApplication;

import java.util.Scanner;

public class ApplianceImplts implements Appliance {
	Scanner sc = new Scanner(System.in);
	String brand;
	double price;

	public void setApplianceDetails() {
		System.out.println("Enter the appliance brand: ");
		brand = sc.nextLine();
		System.out.println("Enter the appliance price: ");
		price = sc.nextDouble();
	}

	public void displayApplianceDetails() {
		System.out.println("Appliance Brand: " + brand);
		System.out.println("Aplliance Price: " + price);
	}

	public double calDiscount() {
		double discount = (price * 10) / 100;
		if (price >= 25000) {
			return discount;
		}
		return 0;
	}

	public double calPrice() {
		double finalPrice = price - calDiscount();
		if (price >= 25000) {
			return finalPrice;
		}
		return price;
	}
}
