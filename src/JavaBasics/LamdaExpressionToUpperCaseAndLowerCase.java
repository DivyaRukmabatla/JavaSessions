package JavaBasics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LamdaExpressionToUpperCaseAndLowerCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Create a list of strings
       List<String> stringList = Arrays.asList("Red", "Green", "Blue", "PINK");
		
       System.out.println(stringList);
       for(String str : stringList) {
    	   System.out.println(str);
       }
       stringList.replaceAll(str -> str.toLowerCase());
       for(String str:stringList) {
    	   System.out.println(str);
       }
        
       stringList.replaceAll(str ->str.toUpperCase());
       for(String str:stringList) {
    	   System.out.println(str);
       }
	}

	}

