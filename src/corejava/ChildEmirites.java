package corejava;

public class ChildEmirites extends ParentAirCraft {

	public static void main(String[] args) {
		
		ChildEmirites c = new ChildEmirites();
		
		c.engine();
		c.safetyGuideline();
		c.bodyColor();
		
	}

	@Override
	public void bodyColor() {
		
		System.out.println("Red color on the body");
		
	}
	
}
