package JavaBasics;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SumOfAllNumbers {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1,4,5,33,22,1,6,7,9);
	    Optional<Integer> sum = list.stream().reduce((a,b)->a+b);
	    System.out.println("sum of numbers"+sum.get());
	}

}
