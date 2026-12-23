package com.multithreading;

public class ImplementationOfSyncBlock {
public static void main(String[] args) {
	ProConBlock pc = new ProConBlock();
	Thread produce = new Thread(()->{
		for(int i = 1;i<5;i++) {
			try {
				pc.producer(i);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}, "Producer");
	
	Thread consume = new Thread(()->{
		for(int i = 1;i<5;i++) {
			try {
				pc.consumer();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	},"Consumer");
	
	consume.start();
	produce.start();
}
}
