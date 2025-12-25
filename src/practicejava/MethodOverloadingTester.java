package practicejava;

class MethodOverloadingTester {

	//metod to find the area of circle 
	public float calculateArea(float a)
	{
		float radius=a;
		return 3.14f*radius*radius;
		
	}
	
	//Method to find the area of Rectangle
	public float calculateArea(float a, float b)
	{
		return a*b;
		
	}
	
	//pass different arguments to test the overloaded methods
	public static void main(String[] args)
	{
		MethodOverloadingTester test = new MethodOverloadingTester();
	    float circleArea = test.calculateArea(1.7f);
	    float rectangleArea = test.calculateArea(2.5f,3.4f);
	    System.out.println("Area of Circle = " + circleArea);
		System.out.println("area of Rectangle = " + rectangleArea);
	}
}
