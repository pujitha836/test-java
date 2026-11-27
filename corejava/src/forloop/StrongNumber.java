//package forloop;
//
//import java.util.Scanner;
//
//public class StrongNumber {
//	
//	long  r=0, fact=1, sum=0, temp;
//	long digit(long num) {
//		temp=num;
//		r=num%10;
//		num=num/10;
//		long fact=factorial(r, temp);
//		return fact;
//	}
//	
//	long factorial(long r, long temp) {
//		long temp1=temp;
//		for(int i=2;i<=r;i++)
//		{
//			fact=fact*i;
//			sum=sum+fact;
//		}
//		long result=check(sum, temp1);
//	}
//	boolean check(long sum, long temp1) {
//		if(sum==temp) {
//			return true;
//		}
//		return false;
//	}
//
//	void main(String[] args) {
//		
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the number to check whether it is Strong number/not: ");
//		long num=sc.nextLong();
//		if(check(sum,num)) {
//			System.out.println("Given number is strong number");
//		}
//		else {
//			System.out.println("Given number is not strong number");
//		}
//		
//		
//	}
//
//}
