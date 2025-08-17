package JavaBasics;

public class IfElseConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * int a= 10; int b=20; if(b>a) { System.out.println("b is greater than a"); }
		 * else { System.out.println("a is greater than b"); } int c=40; int d = 30; //=
		 * is an assignment operator and == is comparison operator if(c==d) {
		 * System.out.println("c and d are equal"); } else{
		 * System.out.println("c and d are not  equal"); } //write a logic to fin the
		 * highest number int a1 =100; int b1 = 200; int c1 =300; if(a1>b1 & a1>c1) {
		 * System.out.println("a1 is the highest"); } else if(b1>a1 & b1>c1) {
		 * System.out.println("b1 is the highest"); } else {
		 * System.out.println("c1 is the highest"); }
		 */
		int marks = 58;
		char grade;
		if (marks >= 85 && marks <=100) {
		    grade = 'A'; 
		}
		else if (marks >=70 && marks <85)
		    grade = 'B';
		else if (marks >=50 && marks <70)
		    
		System.out.println(grade = 'C');
		//System.out.println("Print grade"+grade);
		
		else if (marks >= 35 && marks < 50)
		    grade = 'D';
		else
		    grade = 'F';
		
	}

}
