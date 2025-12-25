package corejava;

public class MethodOverloading {

	public static void main(String[] args) {
		
		MethodOverloading md = new MethodOverloading();
		
		md.login("username", "password");           //non static method
		md.login(88884585  , "password");           //non static method
		md.login(411014    , "password", 77321);    //non static method
		login1(1212, "static");                     //static method //no need to create instance of class
		login2(10, 20);                             //static method //no need to create instance of class
	
	}

	public void login(String s, String r)
	{
	    System.out.println("Login successful using username and password");
	}
	
	public void login(int s, String r)
	{
		System.out.println("Login is successful using phonenumber and password");
	}
	
	public void login(int s, String r,int i)
	{
		System.out.println("Login is successful using phonenumber/pin and password");
	}
	
	public static void login1(int s, String p)
	{
		System.out.println("do Login with static method");
	}
	
	public static int login2(int a, int b)
	{
		int c = a+b;
		System.out.println(a+"+"+b+"="+c);
		return c;
	}
}
