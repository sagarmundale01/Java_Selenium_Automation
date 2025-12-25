package practicejava;

public class AccessModifier {
    
	    String place;
	}
class Student
{
	int id;
	AccessModifier address;
	public static void main(String[] args)
	{
		AccessModifier ad = new AccessModifier();
	   	ad.place = "banglore";
	   	System.out.println("ad.place");
	
	}
}