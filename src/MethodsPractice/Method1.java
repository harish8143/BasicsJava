package MethodsPractice;

 class Computer {
	 void playMusic() {
		 System.out.println("Playing Music");
	 }
	 String getMeAPen(int cost) {
		if(cost>10) {
			return "pen";
		}
		else {
			return "Pen Wont Come For That Price";
		}
	
	 }
}

public class Method1 {
	public  static void main (String[]args) {
	   Computer com = new Computer ();
	   com.playMusic();
	   String str= com.getMeAPen(9);
	   System.out.println(str);
		
	}

}
