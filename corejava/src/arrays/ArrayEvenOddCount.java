package arrays;

import java.util.Scanner;

public class ArrayEvenOddCount {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array: ");
		int size = sc.nextInt();

		int[] arr = new int[size];
		System.out.println("Enter the elements of the array: ");

		int e = 0, o = 0;
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}

		for (int a : arr) {
			if (a % 2 == 0) {
				e++;
			} else {
				o++;
			}
		}
		System.out.println("Even elements count from the array is: "+e);
		System.out.println("Odd elements count from the array is: "+o);
	}
}
