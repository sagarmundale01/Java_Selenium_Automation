package practicejava;

public class MultiDimeArray {

	public static void main(String[] args) {
		
		int[][] myMultiDimArray = new int[2][3];
		
		//another way to declare multi dimensional array
		// int myMultiDimArray[][] = new int[2][3];
		
		myMultiDimArray[0][0] = 2;
		myMultiDimArray[0][1] = 3;
		myMultiDimArray[0][2] = 5;
		myMultiDimArray[1][0] = 6;
		myMultiDimArray[1][1] = 8;
		myMultiDimArray[1][2] = 9;
		
		int[][] myMultiDimArray1 = {{2,3,5} , {6,8,9}};
		
		System.out.println("Two Dimensional Array");
		
		for(int i=0; i<myMultiDimArray1.length; i++)
		{
			for(int j=0; j<myMultiDimArray1[i].length; j++)
			{
			  System.out.println(myMultiDimArray1[i][j]);	      
			}
		}
		
		
		System.out.println("\n" + "Three Dimensional Array");
		
		int[][][] myThreeDArray = new int[2][3][4];
		
		myThreeDArray[0][0][0] = 1;
		myThreeDArray[0][0][1] = 2;
		myThreeDArray[0][0][2] = 3;	
		myThreeDArray[0][0][3] = 4;
	    myThreeDArray[0][1][0] = 5;
	    myThreeDArray[0][1][1] = 6;
	    myThreeDArray[0][1][2] = 7;
	    myThreeDArray[0][1][3] = 8;
	    myThreeDArray[0][2][0] = 9;
	    myThreeDArray[0][2][1] = 10;
	    myThreeDArray[0][2][2] = 11;
	    myThreeDArray[0][2][3] = 12;
	    myThreeDArray[1][0][0] = 13;
	    myThreeDArray[1][0][1] = 14;
	    myThreeDArray[1][0][2] = 15;
	    myThreeDArray[1][0][3] = 16;
	    myThreeDArray[1][1][0] = 17;
	    myThreeDArray[1][1][1] = 18;
	    myThreeDArray[1][1][2] = 19;
	    myThreeDArray[1][1][3] = 20;
	    myThreeDArray[1][2][0] = 21;	
	    myThreeDArray[1][2][1] = 22;
	    myThreeDArray[1][2][2] = 23;
	    myThreeDArray[1][2][3] = 24;
	    
	    
	    for(int i=0; i<myThreeDArray.length; i++)
	    {
	    	for(int j=0; j<myThreeDArray[i].length; j++)
	    	{
	    		for(int k=0; k<myThreeDArray[i][j].length; k++)
	    		{
	    			System.out.println(myThreeDArray[i][j][k]);
	    		}
	    	}
	    }
	    
			
	}

}
