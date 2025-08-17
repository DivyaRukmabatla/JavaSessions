package JavaBasics;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ExceptionPractise4 {
	public static void main(String[] args) {
	File f = new File(System.getProperty("user.dir")+"\\Demo123.txt");
	//below is try with resources ..Auto closable is an interface resource which uses it closed automatically by garbage collector
		try (BufferedReader br = new BufferedReader(new FileReader(f));){
			//fr = new FileReader(f);
			//If you want to read file quickly used bufferd
		    
		   System.out.println(br.readLine()); 
		    //you can't use 2 realted exception in thesame catch 
		} catch (IOException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
	}

}
