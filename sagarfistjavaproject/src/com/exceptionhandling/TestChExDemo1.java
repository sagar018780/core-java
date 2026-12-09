package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

public class TestChExDemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started ");
		File f = new File("D:\\Test\\file21.xl");
//		try {
//			f.createNewFile();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
		f.createNewFile();
		System.out.println("main method ended");
		System.out.println("main method ended");
		System.out.println("main method ended");
		System.out.println("main method ended");
		System.out.println("main method ended");
		System.out.println("main method ended");
	}

}
