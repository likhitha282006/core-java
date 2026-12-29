package svpcet;
/*class A{
	void run() {
		System.out.println("running");
	}
}
class B extends A{
	void stop() {
		System.out.println("stopped");
	}
}
public class Demo1 {
	public static void main(String[] args) {
		B b=new B();
		b.run();
		b.stop();
	}

}*/
 /*class Parent{
	 int number=200;
	 void display() {
		 System.out.println("inside parent");
	 }
	 
 }
 class Child extends Parent{
	 int number=300;
	 void run() {
		 System.out.println(super.number);
		 super.display();
	 }
 }
 class Demo1{
	 pulic static void main(String[] args) {
		 Child c=new Child();
		 c.run();
	 }
 }*/
class Animal{
	void display() {
		System.out.println("I love animals");
	}
}
class Dog extends Animal{
	void pet() {
		System.out.println("Dog is a pet animal");
	}
}
class Cat extends Animal{
	void show() {
		System.out.println("cat is a pet animal");
	}
}
public class Demo1{
	public static void main(String[] args) {
		Cat c=new Cat();
		Dog d=new Dog();
		c.show();
		c.display();
		d.pet();
		d.display();
	}
}
