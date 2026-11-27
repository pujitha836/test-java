package forloop;

import java.util.Scanner;

public class PalindromeOrNot {

	static boolean isPalindrome(long num) {
		long r = 0, rev = 0;
		long temp = num;
		while (num > 0) {
			r = num% 10;
			num = num / 10;
			rev = rev * 10 + r;
		}
		if (temp == rev) {
			return true;
		} else {
			return false;
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to check whether it is palindrome/not");
		long num = sc.nextLong();
		if (isPalindrome(num)) {
			System.out.println("The given number is palindrome..");
		} else {
			System.out.println("No, given is not a palindrome..");
		}
	}

}
