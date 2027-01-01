package in.co.rays.encapsulation;

public class Password {
	
	private String password = "123456";
	
	public void setpassword(String p) {
		password =p;
	}
	
	public void checkpassword(String p) {
		if(password.equals(p)) {
			System.out.println("Correct password");
		}else {
			System.out.println("Wrong password");
			
		}
	}

}
