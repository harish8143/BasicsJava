package Inheritance;

class Vehicle{
	String companyName="";
	int estYear=0;
	int turnOver=0;
	int ActualPrice;
	
	public void check() {
		System.out.println(companyName+"is Established in year"+estYear+"And the turnOver is"+turnOver+"And the ActualPRice is "+ActualPrice);
	}
}

class suzuki extends Vehicle{
	int BasicPrice=100000;
	int ActualPrice=500000;
	suzuki(){
		companyName="Suzuki";
		estYear=1980;
		turnOver=100000000;
		 ActualPrice=500000;
	}
	public void getPrice() {
		System.out.println(ActualPrice);
	}
}

class suzukiEritiga extends suzuki{
	suzukiEritiga(){
		companyName="suzukiEritiga";
		BasicPrice=400000;
		ActualPrice=600000;	
		estYear=2001;
	}
}

class Benz extends Vehicle{
	int BasicPrice=3400000;
	int ActualPrice=4000000;
	Benz(){
		companyName="Benz";
		estYear=1990;
		turnOver=1200000000;
		 ActualPrice=500000;
	}
	public void getPrice() {
		System.out.println(ActualPrice);
	}
}

class BenzGLC extends Benz{
	BenzGLC(){
		companyName="Benz GLC 4Matic";
		BasicPrice=2000000;
		ActualPrice=4800000;
		estYear=2009;
	}
}

public class PracticingHiracheyAndMackingMultiLevel {
	public static void main (String[]args) {
		suzuki s1=new suzuki();
		suzukiEritiga se= new suzukiEritiga();
		Benz s2 = new Benz();
		BenzGLC b= new BenzGLC();
		s1.check();
		se.check();
		se.getPrice();
		s2.check();
		b.check();
		b.getPrice();
	}

}
