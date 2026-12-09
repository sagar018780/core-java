package com.arrays;

public class TestDemo11 {

	public static void main(String[] args) {
		int[] arr = { 1,2,3,4,1,2};
		boolean duplicate = false;

		for (int i = 0; i < arr.length; i++) {

			for (int j = 0; j < i; j++) {
				if (arr[i] == arr[j]) {
					duplicate = true;
					break;
				}

			}
			if (!duplicate) {
				System.out.print(arr[i] + " ");
			}
		}

	}

}
