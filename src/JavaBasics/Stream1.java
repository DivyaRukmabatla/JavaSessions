package JavaBasics;

import java.util.Arrays;
import java.util.List;
import java.util.stream.BaseStream;
import java.util.stream.Stream;

public class Stream1 {
	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(4,5,7,8,9,2);
		System.out.println(num);
		Stream<Integer> data = num.stream();
		/*
		 * long count = data.count(); System.out.println("count..."+count);
		 */
		//data.forEach(n -> System.out.println(n));
		//You can use stream only once
		Stream<Integer> sortedData = data.sorted();
		sortedData.forEach(n -> System.out.println(n));
	
	}

}
