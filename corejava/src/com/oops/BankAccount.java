package com.oops;

public class BankAccount {
	private String accHolderName;
	private double balance;
	
	
	
	public void setAccHolderName(String accHolderName){
		this.accHolderName=accHolderName;
	}
	public String getAccHolderName() {
		return accHolderName;
	}
	
	public void setBalance(double balance) {
		this.balance=balance;
	}
	public double getBalance() {
		return balance;
	}
}
