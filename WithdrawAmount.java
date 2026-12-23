package com.multithreading;

public class WithdrawAmount {

	public synchronized void withdraw() {
              System.out.println(  Thread.currentThread().getName() + "Entered Withdraw Amount");		
              
              try {
            	  Thread.sleep(3000);
              }
              catch(Exception e) {
            	  e.printStackTrace();
              }
              
              System.out.println(Thread.currentThread().getName() + " Transaction Done");
	}
}
