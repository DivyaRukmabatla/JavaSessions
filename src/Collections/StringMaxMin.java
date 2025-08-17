package Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StringMaxMin {

	public static void main(String[] args) {
		String str = "test123";
        int max = 0;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isDigit(ch)) {
                int digit = Character.getNumericValue(ch);

                if (digit > max) {
                    max = digit;
                }

                if (digit < min) {
                    min = digit;
                }
            }
        }

        if (max != Integer.MIN_VALUE && min != Integer.MAX_VALUE) {
            System.out.println("Maximum digit: " + max);
            System.out.println("Minimum digit: " + min);
        } else {
            System.out.println("No digits found in the string.");
        }
    

	}

}
