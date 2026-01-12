package net.evendev.ediae.animals;

public class Mammal extends Animal{
	
	// With private, Dog.java can't access to those parameters
	/*
	private String name;
	private String raza;
	*/
	
	public Mammal(String name, String race, int age) {
		super(name, race, age);
	}

	public Mammal() {
		super.setName("John Doe");
		super.setRace("No race");
	}

	@Override
	public void makeNoise() {
		System.out.println(super.getName() + ": Grrrrrr !!");
	}

	@Override
	public void eat() {
		// TODO Auto-generated method stub
		
	}

}
