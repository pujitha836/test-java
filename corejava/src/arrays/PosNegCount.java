package arrays;

import java.util.Scanner;

public class PosNegCount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int p = 0, n = 0;
		System.out.println("Enter size of the array:");
		int size = sc.nextInt();

		int[] arr = new int[size];
		System.out.println("Enter elements of the array: ");
		
		for (int a : arr) {
			a=sc.nextInt();
			if (a >= 0) {
				p++;
			} else {
				n++;
			}
		}
		System.out.println("count of positive numbers from the given array: " + p);
		System.out.println("count of negative numbers from the given array: " + n);
	}

}
