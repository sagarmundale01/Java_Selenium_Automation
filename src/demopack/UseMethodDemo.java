package demopack;

import corejava.MethodDemo;

public class UseMethodDemo {

	public static void main(String[] args) {
		
		MethodDemo d1 = new MethodDemo();
		UseMethodDemo d2= new UseMethodDemo();
		
		//calling methods from diff package
		d1.diffParameters("Abc", 10, 15);
		
		//calling methods from same package
		d2.dataPack();     //non static method
		demoPack();        //static method 
	}

	//implementing some methods as below
	
	public static void demoPack()
	{
		System.out.println("use demopack");
	}
	
	public void dataPack()
	{
		System.out.println("this is datapack method");
	}
	
}
