package com.multithreading;

public class Interf implements Runnable {

	public void run() {

		for(int i = 0;i<10;i++) {
			System.out.println(i +" " + Thread.currentThread().getName());
		}
	}
}
