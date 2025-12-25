package corejava;

import java.util.LinkedList;

public class LinkedListPractice {

	public static void main(String[] args) {
		
		LinkedList<String> list = new LinkedList<String>();
		
		list.add("One");
		list.add("Two");
		list.add("Three");
		list.add("Four");
		list.add("Five");
		
		System.out.println(list);
		
		System.out.println(list.isEmpty());
		System.out.println(list.remove(1));
		System.out.println(list.size());
		System.out.println(list);

// [One, Two, Three, Four, Five]
//	false
//	Two
//	4
//	[One, Three, Four, Five]
		
		
	}

}
