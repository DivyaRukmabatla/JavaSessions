package JavaBasics;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ExceptionPractise5 {
	public static void main(String[] args) {
		//try can have only 1 finally block 
	
		try {
			int a= 10/0;
		}
		finally {
			System.out.println("hi");
		}

}
}
