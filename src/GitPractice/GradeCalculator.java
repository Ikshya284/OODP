package GitPractice;

public class GradeCalculator {

	int marks1 = 50;
	int marks2 = 60;
	int marks3 = 70;
	int marks4 = 80;
	int marks5 = 90;
	
	public void calculator() {
		int avg = (marks1 + marks2 + marks3 + marks4 + marks5)/5;
		System.out.println("Average marks:"+avg);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		GradeCalculator g = new GradeCalculator();
		g.calculator();
		
		
	}

}
