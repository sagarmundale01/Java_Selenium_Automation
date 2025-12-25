package corejava;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CollectionClass {

	public static void main(String[] args){
		
		List<Integer> list = new ArrayList<Integer>();
		
		list.add(34);
		list.add(9);
		list.add(91);
		list.add(9);
		list.add(29);
		list.add(23);
		list.add(32);
		list.add(31);
		
		System.out.println(list);
		System.out.println("Min element: "+ Collections.min(list));
		System.out.println("Max element: "+ Collections.max(list));
        System.out.println(Collections.frequency(list, 9));
        System.out.println(Collections.frequency(list, 34));
		System.out.println(list.remove(2));
		System.out.println(list);
		System.out.println(list.isEmpty());
		System.out.println(list.size());
		
		Collections.sort(list, Comparator.reverseOrder());
		System.out.println(list);
        
		
		list.clear();
		
		
	}
}
