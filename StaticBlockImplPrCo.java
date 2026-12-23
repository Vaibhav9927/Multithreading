package com.multithreading;

public class StaticBlockImplPrCo {
public static void main(String[] args) {
	PrCoStatic pr = new PrCoStatic();
	Thread producer = new Thread(()->{
		for(int i =1;i<5;i++) {
			try {
				pr.produce(i);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		}
	},"Producer");
	Thread consumer = new Thread(()->{
		for(int i=1;i<5;i++) {
			try {
				pr.consume();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	},"Consumer");
	
	producer.start();
	consumer.start();
}
}
