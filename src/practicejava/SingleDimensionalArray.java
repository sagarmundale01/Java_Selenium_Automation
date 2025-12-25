package practicejava;

public class SingleDimensionalArray {

	public static void main(String[] args) {
		 
		// int myInt = 2; // single variable (another way of saying single dimensional array of size 1)
		 
		int[] myIntArray = new int[10];
		 
		 myIntArray[0] = 10;
		 myIntArray[1] = 20;
		 myIntArray[2] = 30;
		 myIntArray[3] = 40;
		 
		 System.out.println(myIntArray[3]);
		System.out.println(myIntArray.length);
		
		int[] myIntArray1 = {10,20,30,40,50};
		int myIntArray2[] = {10,20,30,40,50};
		
		System.out.println(myIntArray1[1]);
		System.out.println(myIntArray1.length);
		
		System.out.println(myIntArray2[1]);
		System.out.println(myIntArray2.length);
		
		
		String[] myStringArray = new String[5];

        //byte[] anArrayOfBytes;
        //short[] anArrayOfShorts;
        //long[] anArrayOfLongs;
        //float[] anArrayOfFloats;
        //double[] anArrayOfDoubles;
        //boolean[] anArrayOfBooleans;
		
		byte[] anArrayOfBytes1 = new byte[5];
		short[] anArrayOfShorts1 = new short[5];
		long[] anArrayOfLongs1 = new long[5];
		float[] anArrayOfFloats1 = new float[5];
		double[] anArrayOfDoubles1 = new double[5];
		boolean[] anArrayOfBooleans1 = new boolean[5];
		
		
		
		System.out.println(myStringArray.length);
		
		System.out.println(anArrayOfBytes1.length);
		System.out.println(anArrayOfShorts1.length);
		System.out.println(anArrayOfLongs1.length);
		System.out.println(anArrayOfFloats1.length);
		System.out.println(anArrayOfDoubles1.length);
		System.out.println(anArrayOfBooleans1.length);
		
		
	}

}
