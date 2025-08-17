package StreamsPrograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CreateStream {

	public static void main(String[] args) {
	List<String> list =  Arrays.asList("Divya","Krishna","Apple");
	List<String> list1 = Arrays.asList("Mango","Mango");
	List<Integer> ArrayInt = Arrays.asList(1,2,3,4,100);
	//ArrayInt.stream().map(Ar1->Ar1.max(0, 0))
	list.stream();
	//System.out.println(list);
	//Filter elements from stream
	
	List<String> filtered = list.stream().filter(li->li.startsWith("D")).collect(Collectors.toList());
	System.out.println(filtered);
	
	List<String> ContainsFilter=list.stream().filter(li->li.contains("h")).collect(Collectors.toList());
	System.out.println(ContainsFilter);
	//if both the strings are equal distinct will remove duplicates and if count after disctinct is equal to 1 they were equal
	boolean areEqual = list1.stream().distinct().count()==1;
	System.out.println(areEqual);
	//Map  transforms each element and return different version of o/p
	List<Integer> lengList =list.stream().map(String::length).collect(Collectors.toList());
	System.out.println(lengList);
	//FlatMap
	List<String> words  = Arrays.asList("Hello World");
	List<String> Sorted = list.stream().sorted().collect(Collectors.toList());
	System.out.println(Sorted);
	//reverse String
	String str ="Divya";
	String rev ="";
	char[] c = str.toCharArray();
	System.out.println(c);
	for(int i=c.length-1;i>=0;i--) {
		rev=rev+c[i];
	}
	System.out.println("rev  "+rev);
	
	}
	//Map Do


}
