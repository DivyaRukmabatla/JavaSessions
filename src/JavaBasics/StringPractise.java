package JavaBasics;

import java.util.Arrays;

public class StringPractise {

	public static void main(String[] args) {
		int count = 0;
		//because  object of Stringclass  will not print any hash code it is a unique behavior it is called literal.but for any other classes when you create object it prints hash code
		String s2= new String();
		System.out.println(s2);
		StringPractise p = new StringPractise();
		System.out.println(p);
		//Below is stored in String pool
		String s1= "Hello";
		String s5 ="123";
		//Below is stored in head memory
		String s3 = new String("Hello");
		String s4 = "Hello worl^d this is^ divya^ R";
		int j= 123444;
		String s7 =" ";
		System.out.println("Empty or not**"+s7.isEmpty());
		System.out.println("Blank or not**********"+s7.isBlank());
		//== will compare  address 
		System.out.println(s1==s3);
		System.out.println(s1==s4);
		System.out.println(s1.equals(s4));
		System.out.println(s1.equals(s3));	
		System.out.println(s1.contains("h"));
		System.out.println("Contains"+s1.contains("e"));
		System.out.println(s1.startsWith("H"));
		System.out.println(s1.startsWith("e"));
		System.out.println(s1.endsWith("Lo"));
		System.out.println(s4.trim());
		char[] ch = s1.toCharArray();
		//System.out.println(ch);
		System.out.println(s1.indexOf("H"));
		System.out.println(s1.substring(2,5));
		//To print below in Array format we use Arrays.toString()
		//Keep Special charectet in b/w .^is Escaped some times not considered as charecter so we have to keep \\ to consider it as charecter
		System.out.println(Arrays.toString(s4.split("\\^")));
		System.out.println(s4.replace("Hello", "Hi"));
		System.out.println(s4.charAt(1));
		//String convert to integer
		int i = Integer.valueOf(s5);
		System.out.println(i);
		//Integer to String
		String k = String.valueOf(j);
		System.out.println(k);
		System.out.println();
		
		
	}

}
