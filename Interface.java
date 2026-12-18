package svpcet;
interface Animal4{
	void sound();
	void drink();
}
class Cat4 implements Animal4{
	@Override
	public void sound(){
		System.out.println("Cat meows");		
	}
	public void drink(){
		System.out.println("Cat drinks milk");
	}
}
public class Interface {
	public static void main(String[] args) {
		Cat4 c=new Cat4();
		c.sound();
		c.drink();
	}
}
