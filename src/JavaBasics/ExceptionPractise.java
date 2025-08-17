package JavaBasics;

public class ExceptionPractise {
	public static void main(String[] args) {
		//below is run time exception
		try {
			int a = 10/0;
			System.out.println(a);
		}catch(ArithmeticException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		
	}

}
