package GitPractice;

public class Main {

	public static void main(String[] args) {
		
	}

}

class Student{
	int marks;
	String name;
	String module;
}

class Marks{
	Student s = new Student();
	
	public void callMarks() {
		System.out.println("Marks: "+s.marks);
	}
}
