package com.multithreading;

public class StaticImpl {
public static void main(String[] args) {
	Thread t1 = new Thread(()->{
		try {
			Printer.print("Vaibhav");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}, "Thread-1");
	Thread t2 = new Thread(()->{
		try {
			Printer.print("Virat");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}, "Thread-2");
	
	t1.start();
	t2.start();
}
}
