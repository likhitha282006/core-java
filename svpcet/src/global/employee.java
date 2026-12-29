package global;

public class employee {
	String name;
	int age;
	String college;
	employee(String name,int age,String college){
		this.name=name;
		this.age=age;
		this.college=college;
	}
	void display() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(college);
	}
	public static void main(String[] args) {
		employee e=new employee("likhi",20,"SVPCET");
		e.display();
		
	}

}
