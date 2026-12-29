package svpcet;
import java.util.*;

public class Demo3 {
	public static void main() {
		Set <String> name=new HashSet<>();
		name.add("dog");
		name.add("cat");
		name.add("pig");
		System.out.println(name);
		System.out.println(name.contains("dog"));
		name.remove("pig");
		System.out.println(name);
		System.out.println(name.isEmpty());
		name.clear();
		System.out.println(name);
	}

}
