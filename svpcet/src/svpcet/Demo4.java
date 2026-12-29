package svpcet;
import java.util.*;
public class Demo4{
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101, "sree");
		s.put(102,"likhi");
		s.put(103,"pooji");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("sree"));
		System.out.println(s.size());
		s.remove("likki");
		System.out.println(s);
	}
}


