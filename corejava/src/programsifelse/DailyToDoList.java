package programsifelse;

import java.util.Scanner;

public class DailyToDoList {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the time :");
		int time=sc.nextInt();
		if(time>=5 && time<=6) {
			System.out.println("Good Morning!!");
		}
		else if(time>=6 && time<=12) {
			System.out.println("Let's get ready to go to institute");
		}
		else {
			System.out.println("Byeee");
		}
	}

}
