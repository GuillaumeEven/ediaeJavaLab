package net.evendev.ediae.animals;

public class Cat extends Mammal{

	private boolean glutton;
	
	
	public Cat(String name, String race, int age, boolean glutton) {
		super(name, race, age);
		this.glutton = glutton;
	}

	public Cat(String name, String race, int age) {
		super(name, race, age);
		this.glutton = false;
	}

	public boolean isGlutton() {
		return glutton;
	}



	public void setGlutton(boolean glutton) {
		this.glutton = glutton;
	}



	@Override
	public void makeNoise() {
		System.out.println(super.getName() + ": Miau !");
	}
	
}
