package net.evendev.ediae.veterinaria;

public class Dog extends Animal implements IAppointment{
	
	public Dog(String name, String species) {
		super(name, species);
	}
	
	public Dog() {
		super();
	}

	public boolean getAppointment(String date, String hour) {
		System.out.println(this.name + " have an appointment the " + date + " at " + hour);
		return true;
	}	
	
	@Override
	public String emitSound() {
		return ("Ouah Ouah");
	}
	
	

}
