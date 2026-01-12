package net.evendev.ediae.cars;

public class Car extends Vehicles {
	
	// instance attributes
	private int velocidad;
	private String brand;
	private String model;
	
	// Class attributes
	private static int numberOfCars = 0;
	
	public Car(int numberOfWheels, int velocidad, String brand, String model) {
		super(numberOfWheels);
		this.velocidad = velocidad;
		this.brand = brand;
		this.model = model;
		numberOfCars ++;
	}
	
	public int getVelocidad() {
		return velocidad;
	}
	
	public void setVelocidad(int velocidad) {
		this.velocidad = velocidad;
	}
	
	public String getBrand() {
		return brand;
	}
	
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public String getModel() {
		return model;
	}
	
	public void setModel(String model) {
		this.model = model;
	}
	
	public static int getNumberOfCars() {
		return numberOfCars;
	}
	
	public static void setNumberOfCars(int numberOfCars) {
		Car.numberOfCars = numberOfCars;
	}
	
	
	//constructors
	
//		public Car(int velocidad, String brand, String model) {
//			this.velocidad = velocidad;

	public static void main(String[] args) {
		
		// Intanciate cars
		/*
		Car clio = new Car(4, 120, "Renault", "Clio");
		Car clio2 = new Car(4, 120, "Renault", "Clio");
		Car clio3 = new Car(4, 120, "Renault", "Clio");
		Car clio4 = new Car(4, 120, "Renault", "Clio");
		Car clio5 = new Car(4, 120, "Renault", "Clio");
		
		System.out.println(clio4.getNumberOfCars());
		*/

	}


}
