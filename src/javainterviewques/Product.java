package javainterviewques;

public class Product {

	private int productId;
	private String name;
	private float price;
	private int stock;
	
	public int getProductivity()    //Getter method for productId
	{
	  return productId;
	}
	public void setProductId(int productId)  //Setter method for productId
	{
		this.productId = productId;
	}
	public Product(int productId, String name, float price, int stock)
	{
		this.productId=productId;
		this.name=name;
		this.price=price;
		this.stock=stock;
	}
	
	public static void main(String[] args)
	{
		Product pr = new Product(1001,"Rahul",2009, 120);
		
		System.out.println("ProductId: "+ pr.productId);
		System.out.println("Name: "+ pr.name);
		System.out.println("Price: "+ pr.price);
		System.out.println("Stock: "+ pr.stock);
			
	}	
}
