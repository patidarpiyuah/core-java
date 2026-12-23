package com.rays.basic;

public class Palindorme {
	public static void main(String[]args) {
		
		int  num = 121;
		int rev = 0;
		int temp = num;
		
		  while(num>0) {
			  int rem = num %10;
			  rev =rev*10+rem;
			  num =num/10;
			  
		  }
		  if(temp ==rev) {
			  System.out.println("palindorme");
			  
		  }else {
			  System.out.println("not palindorme");
		  }
	}

}
