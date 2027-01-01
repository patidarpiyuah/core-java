package in.co.rays.encapsulation;

public class TestPassword {
	public static void main(String[]args) {
		
		
		Password p = new Password();
		
		p.checkpassword("123456 ");
		p.setpassword("5678");
		p.checkpassword("5678");
		
		
	}

}
