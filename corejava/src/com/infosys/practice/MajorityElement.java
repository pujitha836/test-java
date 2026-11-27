package com.infosys.practice;

import java.util.Scanner;

public class MajorityElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int mc=0;
		System.out.println("Enter n: ");
		int n=sc.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter array elements: ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int r=arr[0];
		for(int i=0;i<n;i++) {
			int c=0;
			for(int j=0;j<n;j++) {
				if(arr[i]==arr[j]) {
					c++;
				}
			}
			if(c>mc) {
				mc=c;
				r=arr[i];
			}
		}
		System.out.println(r);
	}

}
