package svpcet;
import java.util.*;
public class ArrayList {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("likhi");
		s.add("pooji");
		s.add("chandhu");
		s.add("manasa");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(1,"sree");
		System.out.println("students"+s);
		s.remove("pooji");
		System.out.println("students"+s);
		System.out.println("size"+s.size());
		System.out.println("is sree present"+s.contains("sree"));
		
	}

}
