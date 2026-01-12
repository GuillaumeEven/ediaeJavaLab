package net.evendev.ediae.animals;

public class Dog extends Mammal {
	
	private boolean guideDog;
	
	public Dog(String name, String race, int age, boolean guideDog) {
		super(name, race, age);
		this.guideDog = guideDog;
	}

	public Dog () {
		super();
		this.guideDog = false;
	}
	
	public boolean isGuideDog() {
		return guideDog;
	}
	
	public void setGuideDog(boolean guideDog) {
		this.guideDog = guideDog;
	}
	
	@Override
	public void makeNoise() {
		System.out.println(super.getName() + ": Ouah! Ouah!");
	}
	
	
}
