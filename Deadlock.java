package com.multithreading;

class Resource {
	private String name;
	public Resource(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
}



public class Deadlock {
public static void main(String[] args) {
	Resource a = new Resource("Resource-A");
	Resource b = new Resource("Resource-B");
	
	Thread A = new Thread(()->{
		synchronized(a){
			System.out.println("Thread A locked  " + a.getName());
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			synchronized(b) {
				System.out.println("Thread B locked " + b.getName());
			}
			
			
			
			
			
		}
	}, "A");
	
	

}
}
