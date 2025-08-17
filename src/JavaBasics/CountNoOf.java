package JavaBasics;

public class CountNoOf {

	public static void main(String[] args) {
		//Count Upper,lower ,digits,SpecialChar
		String str = "JavA5is&Su6p%eR";
		int uppercasecount = 0;
		int lowercasecount = 0;
		int digitcount = 0;
		int specialcharcount = 0;
		
		for(int i=0;i<str.length();i++) {
			if(Character.isLowerCase(str.charAt(i))) {
				lowercasecount++;
				
			}else if(Character.isUpperCase(str.charAt(i))){
				uppercasecount++;
				
			}else if(Character.isDigit(str.charAt(i))) {
				digitcount++;
			}else {
				specialcharcount++;
			}
			
		}
		System.out.println(lowercasecount);
		System.out.println(uppercasecount);
		System.out.println(digitcount);
		System.out.println(specialcharcount);

	}

}
