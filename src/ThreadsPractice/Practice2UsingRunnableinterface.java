package ThreadsPractice;

class parent implements Runnable{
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

class child implements Runnable{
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
public class Practice2UsingRunnableinterface {
	public static void main (String[]args) {
		Runnable task1=new parent();
		Runnable task2=new child();
		
		Thread t1=new Thread(task1);
		Thread t2=new Thread(task2);
		t1.start();
		t2.start();
		
		try {
			t1.join();
			t2.join();
		}
		catch(Exception e) {
			System.out.println(e);
		}
		System.out.println("After the threads");
	}

}
