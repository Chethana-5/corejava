package svpcet;
class Animals{
	void sound() {
		System.out.println("Animals makes sound");
		}
}
class Dog1 extends Animals{
	@Override
	void sound() {
		System.out.println("Dog barks");		
	}
}
class Cat1 extends Animals{
	@Override
	void sound() {
		System.out.println("Cat meows");
	}
}
public class Polymorphism {
	public static void main(String[] args) {
		Animals a;
		a = new Dog1();
		a.sound();
		a = new Cat1();
		a.sound();
		}

	}
