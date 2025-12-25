package corejava;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashTableExample {

    public static void main(String[] args) {

        // Hashtable is synchronized — thread-safe
        // Hashtable does NOT allow null keys and values
    	
        Hashtable<Integer, String> hm = new Hashtable<>();

        hm.put(0, "Hello");
        hm.put(1, "Goodbye");
        hm.put(42, "Morning");
        hm.put(3, "Evening");

        System.out.println(hm.get(42));   // Morning
        hm.remove(42);
        System.out.println(hm.get(42));   // null

        // Using Generics here to avoid warnings
        
        Set<Map.Entry<Integer, String>> entries = hm.entrySet();
        Iterator<Map.Entry<Integer, String>> it = entries.iterator();

        while (it.hasNext()) 
        {
            Map.Entry<Integer, String> entry = it.next();

            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        }
    }
}
