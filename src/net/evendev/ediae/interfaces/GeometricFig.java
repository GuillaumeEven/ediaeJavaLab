package net.evendev.ediae.interfaces;

public abstract class GeometricFig {
	
	private int sidesNumber;
	
	public GeometricFig(int sidesNumber) {
		this.sidesNumber = sidesNumber;
	}

	public GeometricFig() {
		this.sidesNumber = 0;
	}

	public int getSidesNumber() {
		return sidesNumber;
	}

	public void setSidesNumber(int sidesNumber) {
		this.sidesNumber = sidesNumber;
	}

	public void showSidesNumber() {
		System.out.println("Number of sides: " + this.sidesNumber);
	}
	
	public abstract double perimeter();
	public abstract double area();
	
}
	
	
	
