package svpcet;
import java.util.*;
public class Mapinterface {
	public static void main(String[] args) {
	Map<Integer,String>s=new HashMap<>();
	s.put(101,"Chethana");
	s.put(102,"Lucky");
	s.put(103,"Eshana");
	System.out.println(s.get(103));
	System.out.println(s.containsKey(101));
	System.out.println(s.containsValue("Lucky"));
	System.out.println(s.size());
	s.remove("Eshana");
	System.out.println(s);
}
}
