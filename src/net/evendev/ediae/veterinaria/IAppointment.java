package net.evendev.ediae.veterinaria;

public interface IAppointment {
	
	public static boolean getAppointment(String date, String hour) {
		System.out.println("Your pet have an appointment the " + date + " at " + hour);
		return true;
	}

}
