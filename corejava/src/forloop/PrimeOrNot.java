package forloop;

import java.util.Scanner;

public class PrimeOrNot {
	static boolean isPrime(int n) {
		if(n==0 || n==1) {
			return false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number to check whether the given number is prime or not..!!");
		int n=sc.nextInt();
		boolean result=isPrime(n);
		if(result) {
			System.out.println("Given number is prime...");
		}
		else {
			System.out.println("Given number is not prime...");
		}
	}

}
