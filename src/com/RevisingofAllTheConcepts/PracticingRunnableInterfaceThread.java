package com.RevisingofAllTheConcepts;

class parent1 implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i=1;i<=10;i++) {
			System.out.println("Thread 1");	
		}
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}

class child1 implements Runnable {
	public void run() {
		for (int i=1;i<=10;i++) {
			System.out.println("Thread 2");	
		}
		
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

public class PracticingRunnableInterfaceThread {
	public static void main (String[]args) {
		Runnable task1 =new parent1();
		Runnable task2 =new child1 ();
		Thread t1=new Thread(task1);
		Thread t2=new Thread(task2);
		t1.start();
		t2.start();
		System.out.println(t1.getPriority());
		System.out.println("After the Execution");
	}

}
