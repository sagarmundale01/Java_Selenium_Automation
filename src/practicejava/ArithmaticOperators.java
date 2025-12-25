package practicejava;

public class ArithmaticOperators {

	public static void main(String[] args) {
             
		double balance = 2000;
		double amount = 500;
		double limit = 10000;
		double minBalance = 500;
		
		//short circuit OR operator
		if(!(amount < 0))
		{
			//short circuit AND operator
			if(amount <= limit && (balance - amount) > minBalance)
			{
				balance -= amount;;
				System.out.println("Success");
			}
			else
			{
				System.out.println("Failed");
			}
			
		}
	}

}
