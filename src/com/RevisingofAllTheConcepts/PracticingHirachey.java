package com.RevisingofAllTheConcepts;

class HeroHonda{
	String companyName="HeroHonda";
	int turnOver=100;
	int estYear=1990;
	public void check() {
		System.out.println(companyName+" "+"this is the Company established in the year of"+estYear+"and the turnOver is "+turnOver);

	}
}
class Hero extends HeroHonda{
	Hero(){
	  companyName="Hero";
	  turnOver=500;
	  estYear=1998;
	}
}
class Honda extends HeroHonda{
	Honda(){
		companyName="Honda";
		turnOver=1000;
		estYear=1999;
	}
}


public class PracticingHirachey {
	public static void main (String[]args) {
		Hero h1=new Hero();
		Honda h2=new Honda();
		h1.check();
		h2.check();
	}

}
