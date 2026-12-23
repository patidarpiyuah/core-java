package in.co.rays.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SimpledateFormat {
	public static void main(String[]args)throws ParseException {
		Date d = new Date();
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		System.out.println(sdf.format(d));
		
		System.out.println("----------------");
		
		String dob = "2006-10-20";
		
		System.out.println("String dob=" + dob);
		Date date = sdf.parse(dob);
		
		System.out.println(date);
		
		
		
	}

}
