package svpcet;
class Student;
private String name;
private int age;
Student(String name,int age){
	this.name=name;
	this.age=age;
}
String getName() {
	return name;
}
int getAge() {
	return age;
}
}
public class Demo2 {
	public static void main(String[] args) {
		Student s=new Student("pooji",20);
		String f=s.getName();
		int a=s.getAge();

}

}