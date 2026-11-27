package corejava;

public class LoanManagement {
	
	static {
		System.out.println("---------------Kotak Mahendra Bank customer loan details------------");
		System.out.println();
	}
	String custName;
	double loanAmount;
	float interestRate;
	static int loanYears = 2;

	double calInterest(double loanAmount, float interesetRate) {
		double interest = ((loanAmount * interestRate * loanYears) / 100);
		return interest;
	}

	double calTotalAmount(double interest) {
		double totalAmountPayable = (loanAmount + interest);
		return totalAmountPayable;
	}

	double calMonthlyEMI(double totalAmountPayable, int loanYears) {
		double monthlyEMI = (totalAmountPayable / loanYears) * 12;
		return monthlyEMI;
	}

	void displayLoanSummary(double interest, double totalAmountPayable, double monthlyEMI) {
		System.out.println("Rate of interest is:" + interest);
		System.out.println("Total amount payable including rate of interest is: " + totalAmountPayable);
		System.out.println("Monthly EMI: " + monthlyEMI);
	}

	public static void main(String args[]) {
		
		LoanManagement cust1 = new LoanManagement();
		cust1.custName = "Pujitha";
		System.out.println("Customer name-->>"+cust1.custName);
		cust1.loanAmount=200000;
		cust1.interestRate=2;
		double SI=cust1.calInterest(cust1.loanAmount, cust1.interestRate);
//		double SI = cust1.calInterest(2000, 2);
		double TMP = cust1.calTotalAmount(SI);
		double EMI = cust1.calMonthlyEMI(TMP, loanYears);
		cust1.displayLoanSummary(SI, TMP, EMI);
		System.out.println();

		
		LoanManagement cust2 = new LoanManagement();
		cust2.custName = "Yamini";
		System.out.println("Customer name-->>"+cust2.custName);
		cust2.loanAmount=300000;
		cust2.interestRate=1;
		double si=cust2.calInterest(cust2.loanAmount, cust2.interestRate);
		double tmp = cust1.calTotalAmount(SI);
		double emi = cust1.calMonthlyEMI(TMP, loanYears);
		cust1.displayLoanSummary(si, tmp, emi);
	}

}
