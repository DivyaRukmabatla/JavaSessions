package JavaBasics;

public class OddEvenIndexes {

	public static void main(String[] args) {
		//Oddwords to uppercase and Reverse Even words
		String str = "Divya is a good girl";
		String OutputString ="";
		String[] words = str.split(" ");
		System.out.println(str.length());
		//System.out.println(str.length());
	    for(int i=0;i<=words.length-1;i++) {
	    	
	    	
	    	//System.out.println(s[i]);
	    	String word = words[i];
	    	if(i%2==0) {
	    		OutputString=OutputString+word.toUpperCase();
	    		
	    	}else {
	    		
	    		for(int j=word.length()-1;j>=0;j--) {
	    			OutputString = OutputString+word.charAt(j);
	    			
	    		}
	    		
	    		
	    	}
	    	if(i!=words.length-1) {
	    		OutputString = OutputString+" ";
	    	}
	    	 
	    }
	   
	    
	    System.out.println(OutputString.length());
		
		
		
	}

}
