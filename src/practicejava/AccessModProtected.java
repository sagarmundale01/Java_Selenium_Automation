package practicejava;

class AccessModProtected {

	protected String place;
}

 class PermanentAddress extends AccessModProtected{
	 public static void main(String[] args)
	 {
		 AccessModProtected ad = new AccessModProtected();
		 //this can be accessible within same package
		 ad.place = "Banglore";
		 System.out.println(ad.place);
         
		 //protected access is visible through inheritance
		 PermanentAddress pa = new PermanentAddress();
		 pa.place = "Delhi";
		 System.out.println(pa.place);
		 	 
	 }
 }
