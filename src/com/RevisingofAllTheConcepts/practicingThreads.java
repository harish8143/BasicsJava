package com.RevisingofAllTheConcepts;

class parent extends Thread{
	public void run() {
		for (int i=1;i<=10;i++) {
			System.out.println("Thread 1");
		}
	}
}

class child extends Thread{
	public void run() {
		for (int i=1;i<=10;i++) {
			System.out.println("Thread 2");
		}
	}
}
public class practicingThreads {
	public static void main (String[]args) {
		Thread t1=new parent();
		Thread t2=new child();
		t1.start();
		t2.start();
	}

}
