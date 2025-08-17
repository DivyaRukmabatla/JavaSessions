package JavaBasics;

import java.util.Scanner;

public class SumOfTwonNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(23+56);
		//Using scanner
		Scanner sc = new Scanner(System.in);
		System.out.println("num1 is");
		int num1 = sc.nextInt();
		System.out.println("num2 is:");
		int num2 = sc.nextInt();
		
		int sum = num1+num2;
		System.out.println("sum"+sum);
		 
	}

}
