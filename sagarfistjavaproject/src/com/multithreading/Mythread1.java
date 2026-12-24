package com.multithreading;

public class Mythread1 extends Thread {

	public static void main(String[] args) {

		Mythread1 m = new Mythread1();
		m.start();
		for (int i = 0; i < 10; i++) {
			System.out.println("main method started");
		}

	}

	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println("run method started");
		}
	}

}
