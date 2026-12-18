package svpcet;
abstract class Animal{
	abstract void sound();
	void eat(){
		System.out.println("Animals makes sound");
		}
}
class Dog3 extends Animal{
	@Override
	void sound(){
		System.out.println("Dog barks");		
	}
}
class Cat3 extends Animal{
	@Override
	void sound(){
		System.out.println("Cat meows");
	}
}
public class Abstraction {
	public static void main(String[] args) {
		Dog3 d=new Dog3();
		d.sound();
		Cat3 c=new Cat3();
		c.sound();
	}

}
