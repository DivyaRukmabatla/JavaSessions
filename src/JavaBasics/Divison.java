package JavaBasics;

import java.util.Scanner;

public class Divison {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * Scanner sc = new Scanner(System.in);
		 * System.out.println("Enter first number:"); int num1 = sc.nextInt();
		 * System.out.println("Enter Second number:"); int num2 = sc.nextInt(); int sum
		 * = num1+num2; int divison = num1/num2; System.out.println("Enter Sum"+sum);
		 * System.out.println("Enter Divison"+divison);
		 */
		/*
		 * System.out.println(-5+8*6); System.out.println((55+9) % 9);//modulor returns
		 * reminder System.out.println(20 + -3*5 / 8); System.out.println(5 + 15 / 3 * 2
		 * - 8 % 3);
		 */
		//5+10-2
		
		/*
		 * 125 + 24 = 149 125 - 24 = 101 125 x 24 = 3000 125 / 24 = 5 125 mod 24 = 5
		 */
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number");
		int num1 = sc.nextInt();
		/*
		 * System.out.println("Enter second number"); int num2 = sc.nextInt();
		 */
		//operator precedence
		/*
		 * System.out.println("125+24 is:"+(num1+num2));
		 * System.out.println("125-24 is:"+(num1-num2));
		 * System.out.println("125*24 is:"+(num1*num2));
		 * System.out.println("125/24 is:"+(num1/num2));
		 * System.out.println("125%24 is:"+(num1%num2));
		 */
		/*
		 * 8 x 1 = 8 8 x 2 = 16 8 x 3 = 248
		 * 
		 */
		for(int i=1;i<=10;i++) {
			System.out.println(num1 +"*"+i+"="+(num1*i));		
		}
			
	}

}
