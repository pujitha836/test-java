package arrays;

import java.util.Scanner;

public class FirstNonRepeatingElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array: ");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the elements in an array: ");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}

		for (int i = 0; i < size; i++) {
			int count = 0;
			for (int j = i+1; j < size; j++) {
				if (arr[i] == arr[j]) {
					count++;
				}
			}
			if (count == 0) {
				System.out.println(arr[i]);
				break;
			}
		}
		//System.out.println("Non-repeaping element is not available in the given array...");

	}

}
