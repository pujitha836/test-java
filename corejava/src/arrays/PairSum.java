package arrays;

import java.util.Scanner;

public class PairSum {

	public static void main(String[] args) {
		System.out.println("Displaying the pairs where sum of the elements in the pair equals to give target value");
		System.out.println();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array: ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter the elements in an array: ");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter the target value: ");
		int target=sc.nextInt();
		for(int i=0;i<size;i++) {
			for(int j=i+1;j<size;j++) {
				if(arr[i]+arr[j]==target) {
					System.out.println("("+arr[i]+","+arr[j]+")");
				}
			}
		}
	}

}
  
