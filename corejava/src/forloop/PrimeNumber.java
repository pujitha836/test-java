package forloop;

import java.util.Scanner;

public class PrimeNumber

{

	static boolean isPrime(int n) {
		boolean status = true;
		if (n == 0 || n == 1) {
			status = false;
		}

		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				status = false;
			}
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int count=0;
		int n = sc.nextInt();
		System.out.println("The prime numbers upto given number i.e., "+ n+" :");
		for (int i = 0; i <= n; i++) {
			if (isPrime(i)) {
				System.out.print(i + " ");
				count++;
			}
			
		}
		System.out.println();
		System.out.println("No of prime numbers between 1 and "+n+" is: "+count);
	}
	

}
