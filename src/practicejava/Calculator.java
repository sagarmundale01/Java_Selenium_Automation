package practicejava;

public class Calculator {

	public int CalculateSum(int num1, int num2)
	{
		return num1+num2;
	}
	
	public int CalculateDifference(int num1, int num2)
	{
		return num1-num2;
	}
	
	public static void main(String[] args)
	{
		Calculator c = new Calculator();
		
		int sum = c.CalculateSum(10, 20);
		int difference = c.CalculateDifference(30, 20);
		
		System.out.println("Sum:" +sum+ " Difference:" +difference);
				
	}
}

// public class Calculator{
//	 
//	 public int CalculateSum(int number1, int number2)
//	 {
//		 return number1+number2;
//	 }
//	 
//	 public int CalculateDifference(int number1, int number2)
//	 {
//		 return number1-number2;
//	 }
//	 
//	 public static void main(String[] args)
//	 {
//		 Calculator c = new Calculator();
//		 
//		int sum = c.CalculateSum(50, 80);
//		int diff= c.CalculateDifference(40, 30);
//		 
//		System.out.println("Sum:" +sum+ " Difference:" +diff);
//	 }
//	 
// }