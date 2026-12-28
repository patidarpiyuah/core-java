package in.co.rays.encapsulation;

import java.text.ParseException;

public class TestAccount {
	public static void main(String[]args) throws ParseException {
		
		
		Account a = new Account();
		
		a.setnumber("12345");
		a.setaccount("piyush");
		a.setbalance(20000);
		a.withdrawal(1000);
		 a.deposit(20000);
		
		
		System.out.println(a.getnumber());
		 System.out.println(a.getaccount());
		  System.out.println(a.getbalance());
	}


}
