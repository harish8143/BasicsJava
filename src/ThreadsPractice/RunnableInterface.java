package ThreadsPractice;


class thread3 implements Runnable{
	public void run() {
		for (int i=0;i<=10;i++) {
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

class thread4 implements Runnable{
	public void run() {
		for (int i=0;i<=10;i++) {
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
public class RunnableInterface {
	public static void main (String[]args) {
		Runnable subTask1 = new thread3();
		Runnable subTask2 = new thread4();
		
		Thread t1 = new Thread(subTask1);
		Thread t2 = new Thread(subTask2);
		t1.start();
		t2.start();
		
	}

}
