
class College {
	String Studentname;
	int rollno;
	int yearOfPass;
	double fee;
	String CollegeName;
	int age;
	double percentage;
	
	public College(String Studentname, int rollno, int yearOfPass, double fee, String CollegeName, int age, double percentage) {
		this.Studentname = Studentname;
		this.rollno = rollno;
		this.yearOfPass = yearOfPass;
		this.fee = fee;
		this.CollegeName = CollegeName;
		this.age = age;
		this.percentage = percentage;
	}
	
	void display() {
		System.out.println("StudentName: " + Studentname +
				   ", ROll Number: " + rollno + ", Year Of Pass: " + yearOfPass +
				   ", Fee: " + fee + ", CollegeName: " + CollegeName +
				   ", age" + age + ", Percentage: %" + percentage);
	}
	
}

public class ArrayOfObjects {
	
	public static void main(String[] args) {
		
		College[] col = new College[6];
		col[0] = new College("Venkata narendra reddy", 2425, 2025, 120000.90, "Dhanalakshmi college of Engineering", 21, 7.97);
		col[1] = new College("raju", 2426, 2025, 120000.90, "Dhanalakshmi college of Engineering", 21, 7.97);
		col[2] = new College("sai santhosh", 2427, 2025, 120000.90, "Dhanalakshmi college of Engineering", 21, 7.97);
		col[3] = new College("pavan", 2428, 2025, 120000.90, "Dhanalakshmi college of Engineering", 21, 7.97);
		col[4] = new College("kote", 2429, 2025, 120000.90, "Dhanalakshmi college of Engineering", 21, 7.97);
		col[5] = new College("krishna", 2430, 2025, 120000.90, "Dhanalakshmi college of Engineering", 21, 7.97);
		
		for(College college: col) {
			college.display();
		}
		
	}

}
