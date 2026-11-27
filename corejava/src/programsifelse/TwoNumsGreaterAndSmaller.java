package programsifelse;

import java.util.Scanner;

public class TwoNumsGreaterAndSmaller {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number: ");
		int fNum = sc.nextInt();
		System.out.println("Enter the second number: ");
		int sNum = sc.nextInt();
		if (fNum > sNum) {
			System.out.println("First number " + fNum + " is greater than second number " + sNum + " also "
					+ "second number " + sNum + " is smaller than first number " + fNum);
		} else if (sNum > fNum) {
			System.out.println("Second number " + sNum + " is greater than first number " + fNum + " also "
					+ "first number " + fNum + " is smaller than second number " + sNum);
		} 
	}

}
