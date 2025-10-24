class Student {
	String name;
	int age;
	
	public Student(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	void display() {
		System.out.println("Name: " + name + ", Age: " + age);
	}
}
public class example {

	public static void main(String[] args) {
		
		Student[] students = new Student[3];
		students[0] = new Student("narendra", 20);
		students[1] = new Student("reddy" , 19);
		students[2] = new Student("venkat", 21);
		
		for(Student student : students) {
			student.display();
		}
		
	}
	
}
