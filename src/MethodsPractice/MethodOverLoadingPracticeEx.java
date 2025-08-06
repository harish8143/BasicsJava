package MethodsPractice;

class Animal{
	public void makeSound() {
		System.out.println("It will produce generic sound");
	}
}
class Dog extends Animal{
	public void makeSound() {
		System.out.println("Woof");
	}
}

public class MethodOverLoadingPracticeEx {
	public static void main (String[]args) {
		Dog animal = new Dog();
		animal.makeSound();
	}

}
