package com.exceptionhandling;

import java.io.FileReader;
import java.io.IOException;

public class TestChExDemo2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("main method started");

		FileReader fr = new FileReader("D:\\Test\\file12.txt");
		int i = fr.read();
		while (i != -1) {
			System.out.print((char) i);
			i = fr.read();
			Thread.sleep(100);
		}

		System.out.println("main method ended");
	}

}
