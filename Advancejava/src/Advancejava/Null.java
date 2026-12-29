package Advancejava;

//public class Null {
//	public static void main(String[] args) {
//		String name=null;
//		try {
//			System.out.println(name.length());
//		}
//		catch(NullPointerException e) {
//			System.out.println(e.getMessage());
//		}
//	}
//
//}
public class Null{
	public static void main(String[] args) {
		String value="abc";
		try {
			int number=Integer.parseInt(value);
			System.out.println(number);
		}
		catch(NumberFormatException e) {
			System.out.println(e.getMessage());
		}
	}}