package com.multithreading;

public class MyThread extends Thread{
	
	@Override
	public void run() {
		System.out.println("Child Thread is running" + Thread.currentThread().getName());
	}
public static void main(String[] args) {
	
  
System.out.println(Thread.currentThread().getName());
	
      MyThread t1 = new MyThread();
      t1.start();
      t1.start();
      
}
}
