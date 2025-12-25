package javainterviewques;

 class Product_Constructor {

	//Instance variable
	private int productId;
	private String name;
	private float price;
	private int stock;
	
	//Fields and methods
	public Product_Constructor(int productId, String name) 
	{
		this.productId = 2001;
		this.name = "Lenevo";	
		
	}
	public Product_Constructor(int productId, String name, float price, int stock) 
	{
		this(productId, name);
		this.price=1000;
		this.stock=20;
		
	}
	
	
	public static void main(String[] args) 
	{
		Product_Constructor p1 = new Product_Constructor(101, "HP Laptop", 200, 10);
		
		System.out.println("ProductId: "+p1.productId);
		System.out.println("Product name: "+p1.name);
		System.out.println("Price: "+p1.price);
		System.out.println("Stock: "+p1.stock);
		
	}
	
}
