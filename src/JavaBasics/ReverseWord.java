package JavaBasics;

import java.util.Arrays;

public class ReverseWord {

	public static void main(String[] args) {
		String str = "Divya is a good girl";
		String rev ="";
		System.out.println(str.length());
	    String[] words = str.split("");
		//System.out.println(words);
		for(int i=words.length-1;i>=0;i--) {
			String revWord = "";
			rev = rev+words[i];	
			rev = rev+revWord;
						
		}
		System.out.println(rev.length());
		System.out.println(rev);
		
	}

}
