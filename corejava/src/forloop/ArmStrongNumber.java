package forloop;

import java.util.Scanner;

public class ArmStrongNumber {
	static boolean isArmstrongNumber(int n) {
		boolean status=false;
		int c=0, r=0, temp=n, n1=n, armP=0;
		while(n>0) {
			n=n/10;
			c++;
		}
		while(n1>0) {
			r=n1%10;
			n1=n1/10;
			armP=(int)(armP+Math.pow(r, c));
		}
		if(temp==armP) {
			status=true;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Finding given number is armstrong number or not......");
		System.out.println("Enter a number: ");
		int n=sc.nextInt();
		boolean status=isArmstrongNumber(n);
		if(status) {
			System.out.println("Yes, given number "+ n  + " is an armstrong number......");
		}
		else {
			System.out.println("No, given number "+ n +" is not an armstrong number......");

		}
	}

}
