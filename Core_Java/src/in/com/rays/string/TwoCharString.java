package in.com.rays.string;

public class TwoCharString {
	public static void main(String[] args) {

		String str = "google";
		int count1 = 0;
		int count2 = 0;
		int count3 = 0;
		int count4 = 0;
		
		char c1 = 'g';
		char c2 = 'o';
		char c3 = 'l';
		char c4 = 'e';
		

		for (int i = 0; i < str.length(); i++) {
			if (c1 == str.charAt(i)) {
				count1++;
			}
			if (c2 == str.charAt(i)) {
			
				count2++;
			}
			if (c3== str.charAt(i)) {
				count3++;
			}
			if (c4== str.charAt(i)) {
				count4++;
			}
		}
		
		System.out.println("count of " + c1 + " is: " + count1);
		System.out.println("count of " + c2 + " is: " + count2);
		System.out.println("count of " + c3 + " is: " + count3);
		System.out.println("count of " + c4 + " is: " + count4);
	}

}


