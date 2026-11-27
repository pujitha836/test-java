package forloop;

import java.util.Scanner;

public class ReverseOfNumber {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("----------------Reverse of the given number-----------------");
		long r=0, rev=0;
		System.out.println("Enter the number: ");
		long num=sc.nextLong();
		long temp=num;
		while(num>0) {
			r=num%10;
			num=num/10;
			rev=rev*10+r;
		}
		System.out.println("Reverse number for the given number "+ temp+" is: "+rev);
		if(rev==temp) {
			System.out.println("Given number is palindrome..");
		}
		else {
			System.out.println("Given number is not a palindrome..");
		}

	}
}
