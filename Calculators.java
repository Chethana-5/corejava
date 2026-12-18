package svpcet;
interface Cal{
	void add();
	void sub();
	void mul();
	void div();
}
class Operators implements Cal{
	public void add(int a,int b) {
		System.out.println(a+b);
	}
	public void sub(int a,int b) {
		System.out.println(a-b);
	}
	public void mul(int a,int b) {
		System.out.println(a*b);
	}
	public void div(int a,int b) {
		System.out.println(a/b);
	}
	
}
public class Calculators {
	public static void main(String[] args) {
		Operators o=new Operators();
		o.add(10,20);
		o.sub(50,20);
		o.mul(10,3);
		o.div(90,3);
	}
}
		
		
	