package com.oops;

public class BAcc {

	public static void main(String[] args) {
		
		BankAccount acc1=new BankAccount();
		acc1.setAccHolderName("pujitha");
		acc1.setBalance(20000);
		
		System.out.println(acc1.getAccHolderName());
		System.out.println(acc1.getBalance());
		
	}

}
