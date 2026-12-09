package com.dsa;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
		int[] number = { 1, 2, 3, 4, 5, 6, 7 };
		System.out.println("before sorting...");
		System.out.println(Arrays.toString(number));
		int temp = 0;
		int count1 = 0;
		int count2 = 0;

		for (int i = 0; i < number.length - 1; i++) {
			count1++;
			boolean status = false;
			for (int j = 0; j < number.length - 1 - i; j++) {
				count2++;
				if (number[j] > number[j + 1]) {
					temp = number[j];
					number[j] = number[j + 1];
					number[j + 1] = temp;
					status = true;
				}
			}
			if (!status) {
				break;
			}
		}
		System.out.println(count1);
		System.out.println(count2);
		System.out.println("after sorting...");
		System.out.println(Arrays.toString(number));
	}

}
