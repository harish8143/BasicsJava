package ThreadsPractice;

class thread1 extends Thread{
	public void run() {
	       for (int i=1;i<=10;i++) {
	    		System.out.println("Thread1");
	    		try {
					Thread.sleep(1000);  //This will calculate in seconds//
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	       }
	}
}
 class thread2 extends Thread{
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

public class SingleThread {
	public static void main (String[]args) {
	thread1 subTask1 = new thread1();
	thread2 subTask2 = new thread2();
	subTask1.start();
	subTask2.start();
		
	}

}
