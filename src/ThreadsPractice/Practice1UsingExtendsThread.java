package ThreadsPractice;

class process1 extends Thread{
	public void run() {
		for (int i=1;i<=10;i++) {
			System.out.println("Thread1");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

class process2 extends Thread{
	public void run() {
		for (int i=1;i<=10;i++) {
			System.out.println("Thread2");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

public class Practice1UsingExtendsThread {
	public static void main (String[]args) {
		Thread task1=new process1();
		Thread task2=new process2();
		task1.start();
		
		task1.setPriority(Thread.MAX_PRIORITY);
		System.out.println(task1.getPriority());
	
		task2.start();
	
	}

}
