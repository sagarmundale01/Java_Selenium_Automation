package corejava;

import java.util.*;
import java.util.Map.Entry;


public class HashMapExample {

	public static void main(String[] args) {

	HashMap<Integer, String> hm = new HashMap<Integer, String>();
	
	hm.put(0, "Hellow");
	hm.put(1, "Gudbye");
	hm.put(42, "Morning");
	hm.put(3, "Evening");
	
	System.out.println(hm.get(42));
	hm.remove(42);
	System.out.println(hm.get(42));
	
	Set<Entry<Integer, String>> sn = hm.entrySet();
	System.out.println(sn);
	
	Iterator<Entry<Integer, String>> it = sn.iterator();
	System.out.println("Iterating the HashMap...");
	
	while(it.hasNext())
	{
	   Entry<Integer, String> mp = it.next();
	   
	   System.out.println(mp.getKey());
	   System.out.println(mp.getValue());
	   
	}
  }

}
