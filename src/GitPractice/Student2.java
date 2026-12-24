package GitPractice;

public class Student2 {

	Student2(){
		
	}
	private String name;
	private int age;
	
	public String getname() {
		return name;
	}
	
	public void setname(String name) {
		this.name = name;
		
	}
	
	public int getage() {
		return age;
	}
	
	public void setage(int age) {
		this.age = age;
		
	}
	
	
	public static void main(String[] args) {
		Student2 s = new Student2();
		s.setname("Ikshya");
		System.out.println("Name: "+s.getname());
		
		s.setage(19);
		System.out.println("Name: "+s.getage());
	}
	
	

}
