package com.practice;

class p1 extends Thread{
	public void run () {
		for (int i=0;i<10;i++) {
			System.out.println("Thread1");
		}
	}
}
class c1 extends Thread{
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("Thread2");
		}
	}
}

public class Threads {
	public static void main (String[]args) {
		Thread t1=new p1();
		Thread t2=new c1();
		t1.start();
		t2.start();
	}

}
