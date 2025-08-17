package JavaBasics;

public class StringConcat {
	public static void main(String[] args) {
		//+ concatenation
		//println -is used to print on the console with a new line
		//print -is used to print on the console
		//String class is immutable in nature.Any modification made in the string will reulst in creation of new string in the intern pool.
		int a=100;
		int b= 200;
		String x= "Helloo";
		String y = "World";
		double d = 12.33;
		double d1 = 10.11;
		System.out.println(a+b);
		System.out.println(x+y);
		System.out.println(a+b+x+y);
		System.out.println(x+y+a+b);
		System.out.println(x+y+(a+b));
		System.out.println(a+b+x+y+a+x+b+y);
		System.out.println(a+b+x+y+a+b);
		System.out.println(x+y+d+d1);
		System.out.println(a);
		System.out.println("The value of a is"+a);
		System.out.println("The value of b is "+b);
		System.out.println("Addition of a and b is "+(a+b));
		System.out.print("Hello Selenium ");
		//ln in print is line new
		System.out.println("Hello Testing ");
		System.out.println();
	}

}
