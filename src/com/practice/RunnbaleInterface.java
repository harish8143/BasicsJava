package com.practice;

class  p2 implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i=0;i<10;i++) {
			System.out.println("Thread");
		}
		try {
			Thread.sleep(1000);
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	
}

class c2 implements Runnable{
	public void run() {
		for (int i=0;i<10;i++) {
			System.out.println("Thread2");
		}
		try {
			Thread.sleep(1000);
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
}

public class RunnbaleInterface {
	public static void main (String[]args) {
		Runnable task1=new p2();
		Runnable task2=new c2();
		
		Thread t1=new Thread(task1);
		Thread t2=new Thread(task2);
		t1.start();
		t2.start();
		System.out.println(t1.getPriority());
		System.out.println("After the Threads");
	}

}
