package Collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AddColors {

	public static void main(String[] args) {
		
		List<String> colorsList = new ArrayList<>();
		colorsList.add("Red");
		colorsList.add("Green");
		colorsList.add("Orange");
		colorsList.add("White");
		colorsList.add("White");
		Map<String,Integer> Freq = new HashMap<>();
		
		System.out.println(colorsList);
		for(String color:colorsList) {
			//System.out.println(color);
			Freq.put(color, Freq.getOrDefault(Freq, 0)+1);
			
		}
//		colorsList.add(0, "purple");
//		System.out.println("After adding first index"+colorsList);
		System.out.println("Count"+Freq);
		//retrieve element from specific index
		
		//System.out.println("Retrieve first element--"+colorsList.get(0));
	}

}
