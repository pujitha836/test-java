package forloop;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		long num=sc.nextLong();
		long fact=1;
		if(num>1) {
			for(int i=2;i<=num;i++) {
				fact=fact*i;
			}
			System.out.println("Factorial of the given number is: "+fact);
		}
		else if(num==0 || num==1){
		System.out.println("Factorial of the given number is: 0");
		}
		else {
			System.out.println("Given number is Invalid, must be greater than or equal to zero(0)..!!");
		}
	}

}
