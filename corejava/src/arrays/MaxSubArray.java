//package arrays;
//
//public class MaxSubArray {
//
//	public static void main(String[] args) {
//		int arr[]= {2,9,31,-4,21,7};
//		int k=3, msum=arr[0];
//		for(int i=0;i<arr.length-k;i++) {
//			int cs=0;
//			for(int j=i;j<=k;j++) {
//				cs=cs+arr[j];
//				if(cs>msum) {
//					msum=cs;
//				}
//			}
//		}
//		System.out.println(msum);
//	}
//
//}

package arrays;

public class MaxSubArray {

	public static void main(String[] args) {
		int arr[] = { 2, 9, 31, -4, 21, 7 };
		int k = 3, wsum = 0, msum = arr[0];
		int s = 0, e = k - 1;
		for (int i = 0; i < k; i++) {
			wsum = wsum + arr[i];
		}
		for (int i = k; i < arr.length; i++) {
			wsum = wsum - arr[i - k] + arr[i];
			if (wsum > msum) {
				msum = wsum;
			}
		}
		System.out.println(msum);
		System.out.println("Maximum subarray is: ");
		for (int i = s; i <= e; i++) {
			System.out.print(arr[i] + " ");
		}
	}
}
