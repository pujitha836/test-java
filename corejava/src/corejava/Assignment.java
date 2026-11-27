package corejava;

import java.util.Scanner;

public class Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value of a: ");
		int a=sc.nextInt();
		System.out.println("Enter te value of b: ");
		int b=sc.nextInt();
		Assignment x=new Assignment();
		x.add(a,b);
		x.sub(a, b);
		x.mul(a, b);
		x.div(a, b);
		
		
	}
	void add(int a, int b) {
		System.out.println("Addition of a and b is: "+(a+b));
	}
	void sub(int a, int b) {
		System.out.println("Subtraction of a and b is: "+(a-b));
	}
	void mul(int a, int b)
	{
		System.out.println("Multiplication of a and b is: "+(a*b));
	}
	void div(int a, int b) {
		System.out.println("Division of a and b is: "+(a/b));
	}

}
