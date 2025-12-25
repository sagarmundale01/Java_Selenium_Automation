package practicejava;

public class MethodsDemo {

	public static void main(String[] args) {
		
		MethodsDemo md = new MethodsDemo();
		md.doLogout();
		//md.doLogin(); //non-static method and it's belongs to obejct of class(instance of class
		doLogin();  //static method //doesn't depends on instance of class or object refrence 
        
		md.addNumbers(5,10);
		System.out.println(md.addNumbers(5,10));
		System.out.println(md.addNumbers(5, 15));
		
		md.diffParameters("This is string", 12, 23);
		
	}
	
	public static void doLogin()
	{
		System.out.println("Login Successful");
		
	}
	public void doLogout()
	{
        doLogin();
		System.out.println("Logout Successful");
	}
    
	public int addNumbers(int x,int y)
    {
    	return x+y;
    }
    
    public void diffParameters(String s, int i, float f)
    {
    	System.out.println(s);
    	System.out.println(i);
    	System.out.println(f);
    	
    }
    
	
}
