package com.multithreading;

public class InterfImpl {
public static void main(String[] args) {
	
	System.out.println("Main Starts");
	Runnable r = ()->{
		for(int i = 0;i<22;i++) {
			System.out.println(i + Thread.currentThread().getName());
		}
	};//implementation of runnable interface
	
	Thread t1 = new Thread(r);
	t1.start();
	
	for(int i = 0;i<22;i++) {
		System.out.println(i + Thread.currentThread().getName());
	}
	
	
	System.out.println("Main ends");
	
}
}
