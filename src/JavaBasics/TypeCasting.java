package JavaBasics;

public class TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int to byte means we are putting small object to big container
		String originalStr = "Hello";
		String reversedStr = "";

		for (int i = 0; i < originalStr.length(); i++) {
		  reversedStr = originalStr.charAt(i) + reversedStr;
		}

		System.out.println("Reversed string: "+ reversedStr);

	}

}
