package com.arrays;

public class Array2D {

	public static void main(String[] args) {

		int[][] D2 = new int[3][3];

		D2[0][0] = 1;
		D2[0][1] = 2;
		D2[0][2] = 3;

		D2[1][0] = 4;
		D2[1][1] = 5;
		D2[1][2] = 6;

		for (int i = 0; i < D2.length; i++) {
			for (int j = 0; j < D2[i].length; j++) {
				System.out.println(D2[i][j] + " ");
			}
			System.out.println();
		}

	}

}
