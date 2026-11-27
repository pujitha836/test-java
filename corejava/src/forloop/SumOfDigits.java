package forloop;

import java.util.Scanner;

public class SumOfDigits {
	
	static long sumOfDigits(long num) {
		long sum=0;
		long r=0;
		while(num>0) {
			r=num%10;
			num=num/10;
			sum=sum+r;
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number: ");
		long num=sc.nextLong();
		long sumOfDigits=sumOfDigits(num);
		System.out.println("Sum of digits of the given number: "+sumOfDigits);
	}

}
