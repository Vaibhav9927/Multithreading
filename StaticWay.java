package com.multithreading;

public class StaticWay {

	
	private static int value;
	private static boolean available = false;
	
	public static synchronized void produce(int value) throws InterruptedException {
		while(available) {
			StaticWay.class.wait();
		}
		StaticWay.value = value;
		available = true;
		System.out.println(Thread.currentThread().getName() + " produced " + value);
		StaticWay.class.notify();
	}
	public static synchronized void consume() throws InterruptedException {
		while(!available) {
			StaticWay.class.wait();
		}
		
		available = false;
		System.out.println(Thread.currentThread().getName() + " consumed " + value);
		StaticWay.class.notify();
	}
}
