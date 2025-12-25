package corejava;

//one try can be followed vy multiple catch block
//catch should be an immediate block after try

public class ExceptionDemo {
	
	public static void main(String[] args) {
		
		int b=7;
		int c=0;
		
		try 
		{
			int k=b/c;
			System.out.println(k);	
			
			int arr[] = new int[5];
			System.out.println(arr[7]);
			
		}
		
		catch(ArithmeticException et)
		{
			System.out.println("I catched the Arithmetic exception");
		}
	
		catch(IndexOutOfBoundsException ets)
		{
			System.out.println("I catched the IndexOutOfBounds exception");
		}
		
		finally
		{
			//this block is executed irrespective of excpetion thrown or not
			//this finally block should be written when we use try block 
			
		}
		
		
	}

}
