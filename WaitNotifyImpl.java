package com.multithreading;


 class Shared {

	 public synchronized void  waiting() {
		 System.out.println("Thread is in waiting state");
		 
		 try {
			wait();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 System.out.println("Thread is resumed");
	 }
	 
	 public synchronized void notifying() {
	
		 System.out.println("Notifying the thread");
	 
		 notify();
		 
		 
	 }
	 
	 
	 
}

public class WaitNotifyImpl {

	public static void main(String[] args) throws InterruptedException {
		Shared s = new Shared();
		
		
		Thread t1 = new Thread(()->{
			s.waiting();
		});
		Thread t2 = new Thread(()->{
			s.notifying();
		});
		
		t1.start();
		Thread.sleep(1000);
		t2.start();
	}
}
