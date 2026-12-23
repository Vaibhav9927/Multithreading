package com.multithreading;

public class PrCoStatic {

	
	private int value;
	private boolean available = false;
	public void produce(int value) throws InterruptedException {
		
		synchronized(PrCoStatic.class) {
			while(available) {
				PrCoStatic.class.wait();
			}
			
			this.value = value;
			available = true;
			System.out.println(Thread.currentThread().getName()  + " Produced" + value);
			PrCoStatic.class.notifyAll();
		}
		
	}
	
	public void consume() throws InterruptedException {
		synchronized(PrCoStatic.class) {
			while(!available) {
				PrCoStatic.class.wait();
			}
			
			System.out.println(Thread.currentThread().getName()+ " Consumed" + value);
			available = false;
			PrCoStatic.class.notifyAll();
		}
	}
}
