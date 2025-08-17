package JavaBasics;

public class ToggleCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Divya R";
		StringBuilder sb = new StringBuilder();
		char[] ch =str.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(Character.isUpperCase(ch[i])) {
				sb.append(Character.toLowerCase(ch[i]));	
			}
			else if(Character.isLowerCase(ch[i])) {
				sb.append(Character.toUpperCase(ch[i]));
			}
			else {
				sb.append(ch[i]);
			}
		}
		System.out.println("original string "+str);
		System.out.println("Toggled string "+sb.toString());

	}

}
