package programsifelse;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num=sc.nextInt();
		if(num>=0 || num%2==0) {
			System.out.println("The number "+num+" is positive even");
		}
		else if(num<0 && num%2==0) {
			System.out.println("The number "+num+" is negative even");
		}
		else if (num>0 && num%2!=0){
			System.out.println("The number "+num+" is positive odd");
		}
		else {
			System.out.println("The number "+num+" is negative odd");
		}
	}

}
