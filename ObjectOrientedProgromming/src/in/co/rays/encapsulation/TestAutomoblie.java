package in.co.rays.encapsulation;

import java.text.ParseException;

public class TestAutomoblie{
	public static void main(String[]args) throws ParseException {

	
	
	Automoblie A = new Automoblie();
	
	
	A.setcolor("red");
	A.setspeed(120);
	A.setmake("T");
	
	
	System.out.println(A.getcolor());
	 System.out.println(A.getspeed());
	  System.out.println(A.getmake());
	
	
}
}