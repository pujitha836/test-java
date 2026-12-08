package ATMApplicationOopsPOC;

public class ATMEncap {
	private String accHolderName;
	private String accNumber;
	private double balance;
	private String pin;
	
	public ATMEncap(String accHolderName, String accNumber, double balance, String pin) {
		super();
		this.accHolderName = accHolderName;
		this.accNumber = accNumber;
		this.balance = balance;
		this.pin = pin;
	}

	public void setAccHolderName(String accHolderName) {
		this.accHolderName = accHolderName;
	}

	public String getAccHolderName() {
		return accHolderName;
	}

	public void setAccNumber(String accNumber) {
		this.accNumber = accNumber;
	}

	public String getAccNumber() {
		return accNumber;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public double getBalance() {
		return balance;
	}

	public void setPin(String pin) {
		this.pin = pin;
	}

	public String getPin() {
		return pin;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString();
	}

	

}
