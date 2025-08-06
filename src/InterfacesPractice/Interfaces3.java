package InterfacesPractice;

interface Bike{
	static String name="Hayabusa";
	static int speed=300;
	final int price=10000;
	void running();
	static void getPrice() {
		System.out.println("The Bike you are looking for price is :"+price);
	}
}
class Runningbike implements Bike{
	public void running() {
		System.out.println("The Bike"+" "+name+" "+"is running at the speed of:"+" "+speed+"kmph");
	}
}

public class Interfaces3 {
	public static void main (String[]args) {
		Bike b= new Runningbike();
		b.running();
		Bike.getPrice();
	}

}
