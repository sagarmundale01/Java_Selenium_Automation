package demopack;

public class Cat extends Animal {

	public static void main(String[] args) {
		
		Cat c = new Cat();
		c.makeNoise();
		c.makeNoise1();
	}
	
	public void makeNoise()
	{
		System.out.println("cat makes noise");
	}

	public void makeNoise1()
	{
		System.out.println("Dog makes noise");
	}
	
}
