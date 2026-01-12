package net.evendev.ediae.animals;

public class Main {

	public static void main(String[] args) {
		
		Dog tobby = new Dog("Tobby", "Caniche", 10, false);
		Cat felix = new Cat("Felix", "Persan", 8, true);
		
		tobby.eat();
		tobby.sleep();
		tobby.makeNoise();
		
		felix.makeNoise();
		
		felix.compareAge(tobby);
		

	}

}
