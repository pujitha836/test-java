package programsifelse;

import java.util.Scanner;

public class EligibleForVote {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the age");
		int age=sc.nextInt();
		if(age>=18) {
			System.out.println("Congratulations you are eligible for voting");
		}
		else {
			System.out.println("No you are not eligible, your must be grater than 17 to be eligible for vote..!!");
		}
	}

}
