package svpcet;
import java.util.*;
public class Array {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("Prasanna");
		s.add("Chethana");
		s.add("dharani");
		s.add("Sruthi");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(1,"raskhitha");
		System.out.println("students"+s);
		s.remove("dharani");
		System.out.println("student"+s);
		System.out.println("size"+s.size());
		System.out.println("is Prasanna present"+s.contains("Prasanna"));
	}
}
