package arrays;

public class MinPlatforms {

	public static void main(String[] args) {
		int arr[] = { 900, 940, 950, 1100, 1500, 1800 };
		int dep[] = { 910, 1120, 1130, 1200, 1900, 2000 };
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		for (int i = 0; i < dep.length; i++) {
			for (int j = 0; j < dep.length - i - 1; j++) {
				if (dep[j] > dep[j + 1]) {
					int temp = dep[j];
					dep[j] = dep[j + 1];
					dep[j + 1] = temp;
				}
			}
		}
		int i = 0, j = 0;
		int max = 0, c = 0;
		while (i < arr.length && j < dep.length) {
			if (arr[i] <= dep[j]) {
				c++;
				i++;

				if (c > max) {
					max = c;
				}
			} else {
				c--;
				j++;
			}
		}
		System.out.println(max);
	}

}
