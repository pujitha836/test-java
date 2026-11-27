package forloop;

import java.util.Scanner;

public class MagicNumber {
	static boolean isMagicNum(int n) {
		boolean status=false;
		int r=0, sum=0;
		while(n!=1) {
			sum=0;
			while(n>0) {
				r=n%10;
				n=n/10;
				sum=sum+r;
			}
			n=sum;
		}
		if(sum==1) {
			return true;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Finding given number is magic number or not........");
		System.out.println("Enter a number: ");
		int n=sc.nextInt();
		boolean status=isMagicNum(n);
		if(status) {
			System.out.println("Yes, given number "+n+" is a magic number");
		}
		else {
			System.out.println("No, given number "+n+" is not a magic number");

		}
	}

}
