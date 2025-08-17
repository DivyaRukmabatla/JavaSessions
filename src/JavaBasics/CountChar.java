package JavaBasics;

import java.util.Scanner;

public class CountChar {

	public static void main(String[] args) {
		//********************
		
		int count =0;
		Scanner sc = new Scanner(System.in);
		String input = sc.nextLine();
		System.out.println("no of charecters"+input.length());
		//Entering one charecter in cosole
		char targetChar =sc.next().charAt(0);
		char[] ch = input.toCharArray();
		for(int i =0;i<ch.length;i++) {
			if(input.charAt(i)==targetChar)
			count++;
			
		}
		System.out.println("No of occurances of "+targetChar+" is -"+count);

	}

}
