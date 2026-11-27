package corejavacasestudies;

import java.util.Scanner;

public class ArraysOnlineShoppingApplication {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int sum = 0;
		System.out.println(
				"Shooping Application stores the prices of products which are selected by customer in an array format");
		System.out.println("Enter the number of products you want buy: ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter the " + n + " products prices: ");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		int max = arr[0], min = arr[0];
		for (int i = 0; i < n; i++) {
			sum = sum + arr[i];
			if (arr[i] > max) {
				max = arr[i];
			} else if (arr[i] < min) {
				min = arr[i];
			}
		}
		System.out.println("Total bill amount is: " + sum);
		System.out.println("Highest-paid product: " + max);
		System.out.println("Lowest-paid product: " + min);
		System.out.println("Products which are greater than 500 cost: ");
		for (int i = 0; i < n; i++) {
			if (arr[i] > 500) {
				System.out.println(arr[i]);
			}
		}
	}

}
