package JavaBasics;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		String originalString = "I love you Krishna chaitanya";
		
		String ReverseString = "";
		
		
		  for(int i=0;i<originalString.length();i++) {
			  ReverseString = originalString.charAt(i)+ReverseString;
			  }
		  System.out.println(ReverseString);
		 
		
		}
		 
		
	}

