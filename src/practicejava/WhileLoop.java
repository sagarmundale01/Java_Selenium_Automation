package practicejava;

public class WhileLoop {

	public static void main(String[] args) {
	   //do-while loop
		
		double balance = 0;
		double minbal = 500;
		double depositAmt = 0;
		
		do { 
			System.out.println("$100 have been added to the account");
		    depositAmt = depositAmt + 100;
		
		}
		
		while(depositAmt < minbal);
		
		balance = depositAmt;
		System.out.println("Transaction complete");
		System.out.println("Current balance is: $" + balance);
		

	}

}
