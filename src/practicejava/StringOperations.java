package practicejava;

public class StringOperations {

	public static void main(String[] args)
	{
		
		String str = "Sagar";
		String str1= new String("Sagar");
		
		System.out.println(str  + "\n" +str1);
		
		System.out.println(str == str1);  // false, different references
		
		System.out.println(str.equals(str1)); // true, same content
		
		
		
	}
	
	 
}
