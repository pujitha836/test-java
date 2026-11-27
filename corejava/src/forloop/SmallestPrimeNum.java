package forloop;

/*import java.util.Scanner;

public class SmallestPrimeNum {
	
	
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
		int start=sc.nextInt();
		System.out.println("Enter the end range number to find the smallest prime number within the given range");
		int end=sc.nextInt();
		int count=0;
		for(int i=start;i<=end;i++) {
			if(isPrime(i)) {
				count++;
			}
			if(count==1) {
				System.out.println("Smallest prime number between the range "+ start +" and "+ end +" is: "+i);
				break;
			}
		}
	}
	

}*/

import java.util.Scanner;

public class SmallestPrimeNum {

	static boolean isPrime(int n) {

		if (n == 0 || n == 1) {
			return false;
		}
		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the start range number to find the smallest prime number within the given range");
		int start = sc.nextInt();
		System.out.println("Enter the end range number to find the smallest prime number within the given range");
		int end = sc.nextInt();

		for (int i = start; i <= end; i++) {
			if (isPrime(i)) {
				System.out.println("Smallest prime number between the range "+ start +" and "+ end +" is: "+i);
				break;
			}

		}
	}

}
