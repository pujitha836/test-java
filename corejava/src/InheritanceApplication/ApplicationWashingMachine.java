package InheritanceApplication;

public class ApplicationWashingMachine {

	public static void main(String[] args) {
		WashingMachine wm = new WashingMachine();
		wm.setApplianceDetails();
		wm.setWMDetails();
		System.out.println();
		System.out.println("-------Appliance details---------");
		wm.displayApplianceDetails();
		System.out.println();
		System.out.println("------------Washing Machine details---------");
		wm.displayWMDetails();
		System.out.println();
		System.out.println(
				"Note point: If your appliance price is above or eqaul to 25,000 then only 10% discount will be applied or else no discount...!! ");
		System.out.println();
		double discount = wm.calDiscount();
		double finalPrice = wm.calPrice();
		System.out.println("Discount of the appliance: "+discount);
		System.out.println("Final price including discount: " + finalPrice);
	}

}
