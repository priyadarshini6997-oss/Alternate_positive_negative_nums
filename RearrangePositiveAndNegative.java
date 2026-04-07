package com.in;

import java.util.Arrays;

public class RearrangePositiveAndNegative{
	
	public static void rearrangeNum(int[] arr){
		int n=arr.length;
		int j=0;
		for(int i=0;i<n;i++) {
			if(arr[i]<0) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j++;
			}
		}
		int neg=0;
		int pos=j;
		while(neg<pos && pos<n && arr[neg]<0) {
			int temp = arr[neg];
			arr[neg] = arr[pos];
			arr[pos] = temp;
			neg += 2;
			pos++;
		}
		}
		
	public static void main(String args[]) {
		int[] arr = {1,-2,3,-4,5,-6};
		rearrangeNum(arr);
		System.out.println(Arrays.toString(arr));
}
}

	


