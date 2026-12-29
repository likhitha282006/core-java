package svpcet;

public class Methodoverloading {
	static void dog() {
		System.out.println("Hello guys");
	}
	static void dog(int a,int b) {
		System.out.println("welcome guys");
	}
	static void dog(int d,float c) {
		System.out.println("Bye");
		
	}
	public static void main(String[] args) {
		dog();
		dog(12,90);
		dog(10,20f);
	}

}
