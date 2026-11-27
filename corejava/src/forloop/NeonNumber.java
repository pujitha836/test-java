package forloop;

import java.util.Scanner;

public class NeonNumber {
	static boolean isNeonNumber(int n) {
		boolean status=false;
		int square=n*n, r=0, add=0;
		while(square>0) {
			r=square%10;
			square=square/10;
			add=add+r;
		}
		if(add==n) {
			return true;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Finding given number is Neon number or not.......");
		System.out.println("Enter a number: ");
		int n=sc.nextInt();
		boolean status=isNeonNumber(n);
		if(status) {
			System.out.println("Yes, given number " + n+" is a Neon Number");
		}
		else {
			System.out.println("No, given number " + n+" is not a Neon Number");
		}
	}

}
