package practicejava;

class Employee {

	  int salary = 10000;
	  Employee()
	  {
		  this.salary = 10000;
	  }
	  public void displaySalary() {
		// TODO Auto-generated method stub
		
	}
	Employee(int salary)
	  {
		  this.salary = salary;
	  }
 
	  public void displaySalary1()
	  {
		  System.out.println("Basic salary of employee: "+salary);
	  }
   }

     class PermanentEmployee extends Employee
     {
    	 int salary = 20000;
    	 
    	 void display()
    	 {
    		 //super keyword applied at attribute level
    		 System.out.println("employee salary is : "+super.salary);
    		 System.out.println("Permanent employee salary is: "+salary);
    	 }
    	 
    	 //super salary applied at method level
    	 @Override 
    	 public void displaySalary() {
    		 super.displaySalary1();
    		 System.out.println("Permanent salaryof employee is :"+ salary);
    	 }
     }
   
     class ContractEmployee extends Employee
     {
    	 int noOfHours;
    	 
    	 //supper keyword applied at constructor level
    	 public ContractEmployee()
    	 {
    		 super();
    		 this.noOfHours = 20;
    	 }
    	 
    	 public ContractEmployee(int salary, int noOfHours)
    	 {
    		 super(salary);
    		 this.noOfHours = noOfHours;
    	 }
    	 
    	 public void display() {
    		 System.out.println("details of contract employee is: "+noOfHours+"hours with salary");
    	 }
     }
     
     class Client
     {
    	 public static void main(String[] args) {
    	 PermanentEmployee pe = new PermanentEmployee();
    	 pe.display();
    	 pe.displaySalary();
    	 
    	 ContractEmployee ce1 = new ContractEmployee();
    	 ce1.display();
    	 
    	 ContractEmployee ce2 = new ContractEmployee(30000, 30);
    	 ce2.display();
      	 
    	 
   }
 }