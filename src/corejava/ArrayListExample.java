package corejava;

import java.util.ArrayList;

public class ArrayListExample {

	public static void main(String[] args) {
		
	   //can accept duplicate values --->Arraylist, linkedlist, vector
      //ArrayList<Integer> a = new ArrayList<Integer>();
		
		ArrayList<String> a = new ArrayList<String>();
		a.add("Java");
		a.add("QA");
		a.add("Java");
		a.add(0, "Student");
		System.out.println(a);
		
//		a.remove(1);
//      a.remove("Java");
//      System.out.println(a);
     
		System.out.println(a.get(2)); 
		System.out.println(a.contains("testing"));
		System.out.println(a.indexOf("Java"));
	    System.out.println(a.isEmpty());
		System.out.println(a.size());
		
	}

}
