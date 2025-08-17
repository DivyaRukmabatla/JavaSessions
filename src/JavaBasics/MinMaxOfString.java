package JavaBasics;

public class MinMaxOfString {

	public static void main(String[] args) {
		int maxdigit =0;
		int mindigit =4;//initialize with value greater than any digit
		String str = "Text123";
		char[] c =str.toCharArray();
		int Sum =0;
		for(char c1:c) {
			if(Character.isDigit(c1)) {
				System.out.println(Sum+=c1 -'0');
				//gSystem.out.println(c1);
				int digit = c1-'0';
				//System.out.println(digit);
				if(digit>maxdigit) {
					maxdigit=digit;
					
				}
				if(digit<mindigit) {
					mindigit=digit;
				}
			}
			
			
		}
		
//		System.out.println(maxdigit);
//		System.out.println(mindigit);
	}

}
