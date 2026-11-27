package forloop;

import java.util.Scanner;

public class HappyNumber {
	static boolean isHappyNumber(int n) {
		boolean status = false;
		int r = 0, sum=0;
		while (n != 1) {
			sum=0;
			while (n > 0) {
				r = n % 10;
				n = n / 10;
				sum = sum + (r * r);
			}
			n=sum;
		}
		if (sum == 1) {
			return true;
		}

		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Finding given number is Happy Number or not");
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		boolean status = isHappyNumber(n);
		if (status) {
			System.out.println("Yes, given number " + n + " is a Happy number");
		} else {
			System.out.println("No, given number " + n + " is not a Happy number");

		}
	}

}
