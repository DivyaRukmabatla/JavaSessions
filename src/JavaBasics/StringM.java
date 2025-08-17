package JavaBasics;

public class StringM {
	public static void main(String[] args) {
		String str ="Divya";
		String str1 = str+"R";
		System.out.println(str1.intern());
		//String buffer and builder are classes used to create mutable sequence of charecters .but they ehave a key difference in thread safty and performance.
		//methods in string buffer are synchronized they are used in multi threadedd envts so slow 
		
	}
}
