
package corejavacasestudies;

import java.util.Scanner;

public class ShoppingCartBillingSystem {

	String product_name;
	double price;
	int quantity;

	ShoppingCartBillingSystem() {

	}

	ShoppingCartBillingSystem(String product_name, double price, int quantity) {

		this.product_name = product_name;
		this.price = price;
		this.quantity = quantity;

		double bill = 0;

		bill = this.price * this.quantity;

		if (bill > 5000) {
			bill = bill - (bill * 10) / 100;
		}

		System.out.println("Final bill is: " + bill);
	}

	void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < 5; i++) {
			System.out.println("Enter product name: ");
			product_name = sc.nextLine();
		

			System.out.println("Enter price of the product: ");
			price = sc.nextDouble();
			

			System.out.println("Enter quantity of the respective product: ");
			quantity = sc.nextInt();
			sc.nextLine();
			

			ShoppingCartBillingSystem p1 = new ShoppingCartBillingSystem(product_name, price, quantity);
		}
	}
}
