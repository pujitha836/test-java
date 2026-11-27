package programsifelse;

import java.util.Scanner;

public class Grade {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your marks: ");
		int marks=sc.nextInt();
		if(marks>=90 && marks<=100) {
			System.out.println("Your grade is A");
		}
		else if(marks>=75 && marks <=89) {
			System.out.println("Your grade is B");
		}
		else if(marks>=60 && marks<=74) {
			System.out.println("Your grade is C");
		}
		else if(marks>=40 && marks<=59) {
			System.out.println("Your grade is D");
		}
		else {
			System.out.println("Your are failed, Better luck next time..!!");
		}
	}

}
