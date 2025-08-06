package Inheritance;

class Car{
	String companyName="";
	int estYear=0;
	int turnOver=0;
	
	public void check() {
		System.out.println(companyName+"is Established in year"+estYear+"And the turnOver is"+turnOver);
	}
}

class Honda extends Car{
	Honda(){
		companyName="Honda";
		estYear=1980;
		turnOver=100000000;
	}
}

class Hero extends Car{
	Hero(){
		companyName="Hero";
		estYear=1990;
		turnOver=1200000000;
	}
}

public class Hirachey {
	public static void main (String[]args) {
		Honda honda=new Honda();
		Hero hero = new Hero();
		honda.check();
		hero.check();
	}

}
