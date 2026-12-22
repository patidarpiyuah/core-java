package com.rays.basic;

import java.util.Scanner;

public class Testswitchscnner {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Entre your first digit");
		int a =sc.nextInt();
		System.out.println("Enter your second digit");
		int b =sc.nextInt();
		System.out.println("selectyour operator +,-,*,/");
		String opr = sc.next();
		switch (opr){
		case"+":
			System.out.println(a+b);
			break;
		case"-":
			System.out.println(a-b);
			break;
		case"*":
			System.out.println(a*b);
			break;
		case"/":
			System.out.println(a/b);
			break;
			
		}
		
	}

}
