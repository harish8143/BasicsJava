package Inheritance;

class parent {
	int money=1000;
	void spend(){
		System.out.println("Spend"+" "+money +" "+"on Biryani");
	}
}

class child extends parent{
	void change() {
		System.out.println("I have eat the biryani.So i need Change of"+" "+money);
	}
}

public class SingleLevelInheritance {
	public static void main (String[]args) {
		child c= new child();
		c.spend();
		c.change();
	}

}
