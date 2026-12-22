package com.rays.basic;

public class Armstrong {
	public static void main(String[] args) {

		int num = 371;

		int a = num % 10; 
		int b = (num / 10) % 10; 
		int c = (num / 100)%10;      
		int d = num / 1000; 

		int sum = a*a*a +   b*b*b + c*c*c+ d*d*d;

		if (sum == num) {
		    System.out.println("Armstrong No.");
		} else {
		    System.out.println("Not Armstrong No.");
		}
}
}


