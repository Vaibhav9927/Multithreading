package com.multithreading;

public class LifeCycle {
public static void main(String[] args) throws InterruptedException {
	Runnable r = ()-> System.out.print("Child Thread Running");
	
	Thread t1 = new Thread(r);//creation of the thread ( new state)
	
	t1.start();//Runnable state
	
	t1.sleep(300);//Timed-waiting
	
	
}
}
