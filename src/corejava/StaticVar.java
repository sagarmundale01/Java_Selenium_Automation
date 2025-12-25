package corejava;

public class StaticVar {
	
	String name;                      //Instance variables
	String address;
	static String city = "Banglore";  //class variables
	
	StaticVar(String name, String address)
	{
		this.name = name;             //Local variables
		this.address = address;
	
	}
	
	public void getAdress()
	{
		System.out.println(address);
		System.out.println(city);
	}
	
	
	public static void getCity()
	{
		System.out.println(city);
	}

	public static void main(String[] args) {
		

		StaticVar obj = new StaticVar("Bob","Marthali");
		StaticVar obj1 = new StaticVar("Ram","Jaynagar");
		
		obj.getAdress();
		obj1.getAdress();
		
		//getCity();
		StaticVar.getCity(); 
		
	}

}
