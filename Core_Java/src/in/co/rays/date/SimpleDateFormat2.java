package in.co.rays.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SimpleDateFormat2 {
	public static void main(String[]args) throws ParseException {
		
		Date d = new Date();
		System.out.println(d);
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		System.out.println(sdf.format(d));
		
		String str = "2006-10-20";
		System.out.println(sdf.parseObject(str));
		
		
	}

}
