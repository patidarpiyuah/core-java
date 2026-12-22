package in.com.rays.string;

public class TestStringchar {
	public static void main(String[] args) {

		String text = "Hello World";

		char target = 'o';

		int count = 0;
		for (int i = 0; i < text.length(); i++) {
			if (text.charAt(i) == target) {
				System.out.println( "Found at index:" + i);
				count++;
			}

		}
		if (count == 0) {
			System.out.println("not found");

		}
	}

}
