package demopack;

public class ChildClassDemo extends ParentClassDemo {

	public void engine()
	{
		System.out.println("new engine");
	}
	
	public void colour()
	{
		System.out.println(colour);
	}
	
	public void audioSystem()
	{
		System.out.println("new audio child class"); //child class always override to parent class details
	}
	
	
	public static void main(String[] args) {
		
		ChildClassDemo cd = new ChildClassDemo();
		cd.colour();
        cd.brakes();
        cd.audioSystem();
		
	}

}
