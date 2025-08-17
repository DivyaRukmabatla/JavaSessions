package JavaBasics;

public class ExceptionPractise3 {
	public static void main(String[] args) {
		//below is run time exception
		int numbers[] = {0,2,1,3,4};
		int a;
		//Try will store the code which cause error.So creted numbers []out side the try bloock .Do not declare variable inside try just consume it
		try {
			 a= 10/0;
			System.out.println(a);
			
			System.out.println(numbers[5]);
			
		}catch(IndexOutOfBoundsException| ArithmeticException e) {
			//System.out.println(e.getMessage());
			e.printStackTrace();
		}
		finally {
			//CLose all the open resources
			System.out.println("Calling finally");
		}
	}

}
