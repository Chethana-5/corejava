package svpcet;
class Animals1{
	void display() {
		System.out.println("hi");
	}
		
	}
class Dog2 extends Animals1{
	void show() {
		System.out.println("hello");
		
	}
}
class Cat2 extends Animals1{
	void run() {
		System.out.println("bye");
	}
}


public class Hierachicalinheritence {
	public static void main(String[] args) {
		Dog2 d=new Dog2();
		Cat2 c=new Cat2();
		d.display();
		d.show();
		c.run();
		
		
		}
	}
