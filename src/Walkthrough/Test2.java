package Walkthrough;

class Student{
	String name;
	int age;
	
	Student(String name, int age){
		this.name = name;
		this.age = age;
	}
	
	Student(){
		this("Unknown", 0);
	}
	
	void display() {
		System.out.println("Your Name: "+name+"\nAge is: "+age);
	}
}

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new  Student();
		Student s2 = new Student();
		Student s3 = new Student("Elsa", 32);
		s1.name = "Carver";
		s1.age = 43;
		s3.name = "Suzen";
		
		s1.display();
		s2.display();
		s3.display();


	}

}
