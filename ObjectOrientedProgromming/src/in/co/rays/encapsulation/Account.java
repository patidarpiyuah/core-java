package in.co.rays.encapsulation;

public class Account {
	
	
	private String number;
	private String account;
	private double balance;
	
	
	public String getnumber() {
		return number ;
	}

	public void setnumber(String number) {
		this.number = number;
	}

	public String getaccount() {
		return account;
	}

	public void setaccount(String account) {
		this.account = account;
	}

	public void setbalance(double balance) {
		this.balance = balance;

	}

	public double getbalance() {
		return balance;
	}
	
	
	public void withdrawal(double amount) {
		balance = balance - amount;
	}
	
	public void deposit(double amount) {
		balance = balance + amount;
	}


}
