package com.multithreading;

public class WithdrawImpl {
public static void main(String[] args) throws InterruptedException {
	WithdrawAmount wa = new WithdrawAmount();
	
	Thread t1 = new Thread(()->{
		
		wa.withdraw();
	}, "Thread 1 ");
			
Thread t2 = new Thread(()->{
	wa.withdraw();
}, "Thread 2 ");


t1.start();

Thread.sleep(500);
t2.start();
Thread.sleep(500);
System.out.println( t2.getState() + " Thread 2");
System.out.println( t1.getState() + " Thread 1");
}
}
