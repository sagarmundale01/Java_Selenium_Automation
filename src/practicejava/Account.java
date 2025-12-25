package practicejava;

public class Account {
	
	private double balance = 500.00;
	public double getBalance(int accountId)
	{
		return balance;
	}
			
     public static void main(String[] args)
     {
    	 Account accnt = new Account();
    	 
    	 double value = accnt.getBalance(12345);
    	 System.out.println("The balance is :" + value);
    	 
     }
	
}
