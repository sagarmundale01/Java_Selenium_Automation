package practicejava;

public class Customer {

    private String name;
    private String customerId;

    public Customer(String uname, String ucustomerId)
    {
        name = uname;
        customerId = ucustomerId;
    }

    public String getCustomerName() 
    {
        return name;
    }
    
    public String getCustomerId() 
	{
		return customerId;
	}
}
