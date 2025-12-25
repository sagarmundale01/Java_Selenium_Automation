package practicejava;

public class ShiftOperator {

	public static void main(String[] args) {
		
		int a = 10;
		int b = 2;
		int c = a<<b;
		
		System.out.println("a<<b: "+c);
        System.out.println("Binary value of 10 is: "+ Integer.toBinaryString(10));
		System.out.println("Binary vlaue of 2 is: "+  Integer.toBinaryString(2));
        System.out.println("Binary value of 40 is: "+ Integer.toBinaryString(40));
        
        int d = a>>b;
		System.out.println("a>>b: "+d);        
	    
	}

}
