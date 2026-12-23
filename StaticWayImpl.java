package com.multithreading;

public class StaticWayImpl {
public static void main(String[] args) {
	
	Thread produce = new Thread(()->{
		for(int i =1;i<5;i++) {
			try {
				StaticWay.produce(i);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}," Producer");
	
	Thread consume = new Thread(()->{
		for(int i =1;i<5;i++) {
			try {
				StaticWay.consume();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	},"Consumer ");
	produce.start();
	consume.start();
}
}
