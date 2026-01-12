package net.evendev.ediae.veterinaria;

public abstract class Animal {
	protected String name, species;
	
	public Animal(String name, String species) {
		this.name = name;
		this.species = species;
	}
	
	public Animal() {
		this.name = "No name";
		this.species = "" ;
	}

	public String getName() {
		return name;
	}

	public String getSpecies() {
		return species;
	}

	public void sleep() {
		System.out.println(this.name + " is sleeping");
	}
	
	public abstract String emitSound();
	
}
