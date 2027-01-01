package in.co.rays.inheritance;

public class TestPerson {
	public static void main(String[]args) {
		
		Businrssman B = new Businrssman();
		B.setIncome(10);
		
		System.out.println(B.getIncome());
		
		System.out.println("---------");
		
		
		Doctor d = new Doctor();
		d.setRedgistrationNO("55");
		
		System.out.println(d.getRedgistrationNO());
		
		System.out.println("----------");
		
		
		Student s = new Student();
		s.setRollNO("66");
		s.setMarks(59);
		
		System.out.println(s.getRollNO());
		 System.out.println(s.getMarks());
	}

}
