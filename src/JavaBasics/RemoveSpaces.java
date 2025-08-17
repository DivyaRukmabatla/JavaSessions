package JavaBasics;

public class RemoveSpaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Divya chaitanya";
		removeSpaces(str);
		
	}
	public static void removeSpaces(String k) {
		String k1 = k.replaceAll("\\s", "");
		System.out.println(k1);	
	}
}
