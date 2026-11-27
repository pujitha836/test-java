package arrays;

public class MinMax {

	public static void main(String[] args) {
		int arr[] = { 7, 3, 2, 1, 14, 5, 22, 43, };
		int min = arr[0];
		int max = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
			} else if (arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println("Minimum element is: " + min);
		System.out.println("Maximum element is: " + max);
	}
}
