package net.evendev.ediae.animals;

public abstract class Animal {
	
	private String name;
	private String race;
	private int age;
	
	public Animal(String name, String race, int age) {
		this.name = name;
		this.race = race;
		this.age = age;
	}
	
	public Animal() {
		this.name = "No name";
		this.race = "No race";
		this.age = 0;
	}

	// GETTERS AND SETTERS
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRace() {
		return race;
	}

	public void setRace(String race) {
		this.race = race;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	public void sleep() {
		System.out.println(this.name + ": I'm sleeping");
	}
	
	public void compareAge(Animal other) {
		if (this.age > other.age) {
			System.out.println(this.name + ": I'm older !");
		} else {
			System.out.println(this.name + ": I'm younger !");
		}
	}

	/**
	 *  Je mets abstract pour obliger les classes filles
	 *  a créer ces methodes
	 */
	public abstract void eat();
	public abstract void makeNoise();
}
