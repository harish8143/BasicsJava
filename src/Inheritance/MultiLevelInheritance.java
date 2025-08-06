package Inheritance;

class Bike{
	String name ="Bike";
	int topSpeed=0;
	void run() {
		System.out.println(name+" "+"is running in"+" "+topSpeed+" "+"kpmh");
	}
}

class suzukiHayabusa extends Bike{
	int price=200000;
	suzukiHayabusa(){
		name="HayaBuzza";
		topSpeed=200;
	}
	public void getPrice() {
		System.out.println(price);
	}
}
class suzukiHayabusaJr extends suzukiHayabusa{
	suzukiHayabusaJr(){
		name="suzukiHayabuzzaJr";
	}
}
class suzukiHayabusaJrJr extends suzukiHayabusaJr{
	suzukiHayabusaJrJr(){
		name="suzukiHayabusaJrJr";
		price=700000;
	}
}

public class MultiLevelInheritance {
	public static void main (String[]args) {
		suzukiHayabusa s1= new suzukiHayabusa();
		suzukiHayabusaJr s2= new suzukiHayabusaJr();
		suzukiHayabusaJrJr s3= new suzukiHayabusaJrJr();
		s1.run();
		s2.run();
		s2.getPrice();
		s3.run();
		s3.getPrice();
	}

}
