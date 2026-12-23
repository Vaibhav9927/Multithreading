package com.multithreading;

public class ConsandProImpl {
public static void main(String[] args) {
	ConsumerAndProducer c = new ConsumerAndProducer();
	Thread produce = new Thread(()->{
		for(int i = 1;i<=5;i++) {
			try {
				c.producer(i);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}, " Producer");
	
	Thread consume = new Thread(()->{
		for(int i = 1;i<5;i++) {
			try {
				c.consumer();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}, " Consumer ");
	
	
	consume.start();
	produce.start();
}
}
