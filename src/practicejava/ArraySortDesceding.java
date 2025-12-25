package practicejava;

import java.util.Arrays;
import java.util.Collections;

public class ArraySortDesceding {
	
	public static void main(String[] args) {

	        Integer[] arr = {5, 2, 9, 1, 7};

	        Arrays.sort(arr, Collections.reverseOrder());

	        System.out.println("Descending Order: ");
	        
	        for (int num : arr) 
	        {
	            System.out.print(num + " ");
	            
	        }
	    }
	}


//  Output: 
//  Descending Order:
//  9 7 5 2 1
//int[] arr = {5,6,8,3,4,5};
