package practicejava;

import java.util.Arrays;

public class ArraySortAscending {
					
//		int[] arr = {5,2,8,1,3,6,4,7};
//		
//		// Bubble Sort Algorithm
//		for(int i=0; i<arr.length-1; i++)
//		{
//			for(int j=0; j<arr.length-1-i; j++)
//			{
//				if(arr[j] > arr[j+1])
//				{
//					// swap
//					int temp = arr[j];
//					arr[j] = arr[j+1];
//					arr[j+1] = temp;
//				}
//			}
//		}
//		
//		// Print sorted array
//		System.out.println("Sorted Array in Ascending Order: ");
//		for(int num : arr)
//		{
//			System.out.print(num + " ");
//		}
//
//	}
	
	
	    public static void main(String[] args) {

	        int[] arr = {5, 2, 9, 1, 7};

	     // ascending order
	        Arrays.sort(arr); 

	        System.out.println("Ascending Order:");
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	    }
	}





