package programsifelse;

import java.util.Scanner;
 
public class OnlineVotingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age: ");
		int age = sc.nextInt();
		if (age >= 18) {
			System.out.println("Enter your gender m/f m for male and f for female");
			String gender = sc.next();
			if (gender.equalsIgnoreCase("m") || gender.equalsIgnoreCase("f")) {
				System.out.println("Enter your voter Id to verify");
				int voterId=sc.nextInt();
				System.out.println("Below are the list of political parties Id's, vote for your political candidate which you want to");
				System.out.println("Id-1: Laag party(leader name: Chandra babu)");
				System.out.println("Id-2: Yerri party(leader name: Jagan mohan)");
				System.out.println("Id-3: Waste party(leader name: Rajiv Gandhi)");
				System.out.println("Id-4 : Worth party(leader name: Vijay Thalapathy)");
				System.out.println();
				System.out.println("Enter the Party Id number which you want to vote for:");
				int id=sc.nextInt();
				if(id==1) {
					System.out.println("You are Laag party(leader name: Chandra babu)");
				}
				else if(id==2) {
					System.out.println("You are voted for Yerri party(leader name: Jagan mohan)");
				}
				else if(id==3) {
					System.out.println("You are voted for Waste party(leader name: Rajiv Gandhi)");
				}
				else if(id==4) {
					System.out.println("You are voted for Worth party(leader name: Vijay Thalapathy)");
				}
				else {
					System.out.println("You are successfully voted for nota");
				}
			} else {
				System.out.println("Your gender is ineligible to vore or check once if you entered wrongly..");
			}
		} else {
			System.out.println("You are not eligible to vote, you must have atleast 18 years to be eligible!!");
		}
	}

}
