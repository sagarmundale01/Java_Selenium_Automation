package practicejava;

//default constructor

class Student1 {

	   private int studentId;
	   private String studentName;
	   
	   public int getStudentId()
	   {
		   return studentId;
	   }
	
	   public void getStudentId(int studentId)
	   {
		   this.studentId = studentId;
	   }
	 
       public String getStudentName()
       {
    	   return studentName;
       }
	   
       public void getStudentName(String studentName)
       {
    	   this.studentName = studentName;
       }
       
       public static void main(String[] args)
       {
    	   //default consturctor
    	   Student1 objStudent = new Student1();
    	   System.out.println(objStudent.getStudentName()+":"+objStudent.getStudentId());
       }
        
}
