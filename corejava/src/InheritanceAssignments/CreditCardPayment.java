package InheritanceAssignments;

public class CreditCardPayment implements Payment {

	@Override
	public void makePayment() {
		System.out.println("Payment mode is Credit-Card");
	}
}
