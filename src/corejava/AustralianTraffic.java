package corejava;

import demopack.CentralTraffic;

public class AustralianTraffic implements CentralTraffic, ContinentalTraffic {

	public static void main(String[] args) {
		
		CentralTraffic a = new AustralianTraffic();
		
		a.greenGo();
		a.redStop();
		a.flashYellow();		
		
		AustralianTraffic at = new AustralianTraffic();
		ContinentalTraffic ct = new AustralianTraffic();
		
		at.walkonsymbol();
		ct.Trainsymbol();
		
	}

	@Override
	public void greenGo() {
		
		System.out.println("greenGo implementation");
		
	}

	@Override
	public void redStop() {

		System.out.println("redStop implementation");
		
	}

	@Override
	public void flashYellow() {

		System.out.println("flashYellow implementation");
		
	}

	@Override
	public void Trainsymbol() {
		
		System.out.println("Trainsymbol");
		
		
	}

	public void walkonsymbol() {
		
		System.out.println("walkonsymbol");
		
	}

}
