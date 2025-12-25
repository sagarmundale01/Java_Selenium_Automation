package corejava;

public class MethodDemo {

	public static void main(String[] args) {
		
		MethodDemo m = new MethodDemo();
		
		m.doLogin();
		m.doLogout();
		addNumbers(5, 10);    //static method
		m.diffParameters("This is string value", 10, 25);
	}

	public void doLogin()
	{
	
		System.out.println("login  is successful");
		
	}
	
	public void doLogout()
	{
		doLogin();
		System.out.println("Logout is successful");
	}

	public static  void addNumbers(int a, int b)
	{
	  
			System.out.println(a+b);	
	}
	
	public void diffParameters(String str, int i, float f)
	{
		System.out.println(str);
		System.out.println(i);
		System.out.println(f);
		
	}
	
}
