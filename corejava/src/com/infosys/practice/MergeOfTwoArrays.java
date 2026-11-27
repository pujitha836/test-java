package com.infosys.practice;

import java.util.Scanner;

public class MergeOfTwoArrays {

	public static void main(String[] args) {
//		public void merge(int[] nums1, int m, int[] nums2, int n) 
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter m value: ");
		int m = sc.nextInt();
		System.out.println("Enter n value: ");
		int n = sc.nextInt();

		int nums1[] = new int[m+n];
		System.out.println("Enter nums1 array elements:");
		for (int i = 0; i < nums1.length; i++) {
			nums1[i] = sc.nextInt();
		}

		int nums2[] = new int[m+n];
		System.out.println("ENter nums2 array elements:");
		for (int i = 0; i < nums2.length; i++) {
			nums2[i] = sc.nextInt();
		}

		int arr[] = new int[m + n];

		for (int i = 0; i < m; i++) {
			arr[i] = nums1[i];
		}
		for (int i = 0; i < n ; i++) {
			arr[m + i] = nums2[i];
		}

		int temp = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length-i-1; j++) {
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		for(int i=0;i<arr.length;i++) {
			nums1[i]=arr[i];
			System.out.println(nums1[i]+" ");
		}

	}

}
