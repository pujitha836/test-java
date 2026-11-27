package arrays;

public class KthLargestElement {

	public static void main(String[] args) {
		int arr[]= {1,10,25,34,15,21};
		int k=3, temp=0;
		for(int i=0;i<k;i++) {
			for(int j=0;j<arr.length-i-1;j++) {
				 if(arr[j]<arr[j+1]) {
					 temp=arr[j];
					 arr[j]=arr[j+1];
					 arr[j+1]=temp;
				 }
				 
			}
		}
//		for(int i=0;i<arr.length;i++) {
//				System.out.println(arr[i]+" ");
//		}
		System.out.println(k+"(st/th/rd)"+" larget element is: ");
		System.out.println(arr[k-1]);
		
	}

}
