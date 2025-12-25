package corejava;

public class ChildDemo extends ParentDemo {

	String name = "QA Click_ChildClass";
	
	//constructor
	public ChildDemo() 
	{
	   super();  //always be at first line
	   System.out.println("Child class constructor");
	}
	
	public void getStringData()
	{
		System.out.println(name);
	    System.out.println(super.name);   //super keyword refers to parent class
			
	}
	
	public void getData()
	{
		super.getData();
		System.out.println("I am from child class");
	}
	
		
	public static void main(String[] args) {

		ChildDemo cd = new ChildDemo();
		
        cd.getStringData();
        cd.getData();
        
	}

}
