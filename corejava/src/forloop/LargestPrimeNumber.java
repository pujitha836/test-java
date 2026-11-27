package forloop;

import java.util.Scanner;

public class LargestPrimeNumber {
	static boolean isPrime(int n) {
		if(n==0 || n==1) {
			return false;
		}
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the start range number to find the smallest prime number within the given range");
		int start = sc.nextInt();
		System.out.println("Enter the end range number to find the smallest prime number within the given range");
		int end = sc.nextInt();
		for(int i=end;i>=start;i--) {
			if(isPrime(i)) {
				System.out.println("Largest prime number in a given range is: "+i);
				break;
			}
		}
	}

}
