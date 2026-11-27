package InheritanceAssignments;

public class UPIPayments implements Payment {
	
	@Override
	public void makePayment() {
		System.out.println("Payment mode is UPI");
	}

}
