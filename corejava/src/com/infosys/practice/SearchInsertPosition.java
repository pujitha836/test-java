package com.infosys.practice;

import java.util.Scanner;

public class SearchInsertPosition {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n: ");
		int n=sc.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter array elements: ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter target element: ");
		int t=sc.nextInt();
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==t) {
				System.out.println(i);
				break;
			}
			else if(arr[i]>t) {
				System.out.println(i);
				break;
			}
			else {
				System.out.println(arr.length);
				break;
			}
		}
			
		
	}

}
