package practicejava;

public class Pract_Employee_Constructor {

	private String name;
	private int id;
	private String department;
	
	//constructor to initialize only name
	public Pract_Employee_Constructor(String name)
	{
		 this.name=name;
	}
	
	//constructor to initializze name and id
	public Pract_Employee_Constructor(String name, int id)
	{
		this.name=name;
		this.id=id;
	}
	
	//constructor to initialize name,id and department
	public Pract_Employee_Constructor(String name, int id, String department)
	{
		this.name=name;
		this.id=id;
		this.department=department;
	}
	
	//method to desplay employee details
	public void displayDetails()
	{
		System.out.println("Name: "+ name);
		if(id !=0)
		{
			System.out.println("ID: "+ id);
		}
		if(department != null)
		{
			System.out.println("Department: "+ department);
		}
	}
	
	public static void main(String[] args)
	{
		Pract_Employee_Constructor emp1 = new Pract_Employee_Constructor("Geeks");
		emp1.displayDetails();
		
		Pract_Employee_Constructor emp2 = new Pract_Employee_Constructor("Geeks2", 1001);
		emp2.displayDetails();
		
		Pract_Employee_Constructor emp3 = new Pract_Employee_Constructor("Geeks3", 1002, "Engineering");
	    emp3.displayDetails();
	
	}
	
}
