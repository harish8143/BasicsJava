package ThreadsPractice;

	class Ex1 extends Thread{
//	    This is the Deafult method in Threads
		public void run() {
			for (int i=1;i<=10;i++) {
				System.out.println("Thread"+i);
			}
		}
	}
	class Ex2 extends Thread{
		public void run() {
			for (int j=1;j<=10;j++) {
				System.out.println("Thread"+j);
			}
		}
	}

	public class PracticingOnce {
		public static void main (String[]args) {
			Thread t1=new Ex1();
			Thread t2=new Ex2();
			t1.start();
			t2.start();
			
		}

	}


