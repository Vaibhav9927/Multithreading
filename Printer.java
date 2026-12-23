package com.multithreading;

public class Printer {

//	
//	public static synchronized void produce() {
//	System.out.println("Enters produce method");
//	}
//	
//	public static synchronized void consume() {
//	System.out.println("Enters consume method");	
//	}
	
	public static void print(String doc) throws InterruptedException {
		System.out.println(Thread.currentThread().getName() + "Enters the produce method");
		synchronized(Printer.class){
			System.out.println(Thread.currentThread().getName() + "Started Printing the " + doc);
			Thread.sleep(1000);
			System.out.println(Thread.currentThread().getName() + "Completed the printing");
		}
		System.out.println(Thread.currentThread().getName() + "Exiting the method");
		
		
	}
}
