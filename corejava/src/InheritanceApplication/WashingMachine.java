package InheritanceApplication;

public class WashingMachine extends ApplianceImplts {

	double capacity;
	String mode;

	public void setWMDetails() {
		System.out.println("Enter the washing machine capacity in KG: ");
		capacity = sc.nextDouble();
		sc.nextLine();
		System.out.println("Enter the washing machine mode: ");
		mode = sc.nextLine();
	}

	public void displayWMDetails() {
		System.out.println("Washing Machine Capacity in KG: " + capacity);
		System.out.println("Washing Machine Mode: " + mode);
	}
}
