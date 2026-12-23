package com.multithreading;

public class ConsumerAndProducer {

private int value;
private boolean available = false;

public synchronized void producer(int value) throws InterruptedException {
	while(available) {
		wait();
	}
	
	this.value=value;
	available = true;
	
	System.out.println(Thread.currentThread().getName() + " Produced " + value);
	notify();
}

public synchronized void consumer() throws InterruptedException {
	while(!available) {
		wait();
	}
	
	System.out.println(Thread.currentThread().getName() + " Consumed " + value);
	available = false;
	notify();
}

}



