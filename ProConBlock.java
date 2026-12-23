package com.multithreading;

public class ProConBlock {

	
	private int value;
	private boolean available = false;
	
	public void producer(int value) throws InterruptedException {
		
		System.out.println("Entering The Factory");
		
		synchronized(this) {
			while(available) {
				wait();
			}
			this.value = value;
			available = true;
			System.out.println(Thread.currentThread().getName() + " Produced" + value);
			notify();
		}
	}
	
	public void consumer() throws InterruptedException {
		System.out.println("Entering The Mall");
		synchronized(this) {
			while(!available) {
				wait();
			}
			System.out.println(Thread.currentThread().getName() + " Consumed " + value);
			available = false;
			notify();
		}
	}
}
