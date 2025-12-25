package practicejava;

public class DataType {
  public static void main(String[] args){
	  
	  int studentId = 1001;
	  long contact = 9000992332l;
	  float percentage = 89.98f;
	  String name = "Peter";
	  boolean isDayScholar = true;
	  
	  System.out.println(studentId+ ":" +contact+ ":" +percentage+ ":" +name+ ":" +isDayScholar);
	    
	  //Switch case
	  int choice = 2;
	  switch(choice)
	  {
	  
	  case 1: System.out.println("Entry deposition");
	  break;
	  case 2: System.out.println("Display operations");
	  break;
	  case 3: System.out.println("deposit operation");
	  break;
	  
	  default:System.out.println("Invalid choice");
	  
	  }
	  
	  
  }
}
