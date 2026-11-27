package arrays;

public class MajorityArrayElement {

	public static void main(String[] args) {
		int arr[] = { 2, 1, 0, 5, 4, 2, 3, 2, 3, 3, 3};
		int mcount = 0;
		int rep=arr[0];
		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
				}
			}
			if(count>mcount) {
				mcount=count;
				rep=arr[i];
			}
		}
		System.out.println(rep);
		
	}

}
