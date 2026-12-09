package com.exceptionhandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class LabTask1 {

	public static void main(String[] args) throws IOException, InterruptedException {
//		IOException
//		FileNotFoundException
		System.out.println("main method started");
		File f = new File("D:\\\\Test\\\\file12.txt");
		f.createNewFile();

//		InterruptedException
		try (FileReader fr = new FileReader("D:\\\\Test\\\\file12.txt")) {
			int i = fr.read();
			while (i != -1) {
				System.out.print((char) i);
				i = fr.read();
				Thread.sleep(100);
			}

		}
//		SQLException

	}

}
