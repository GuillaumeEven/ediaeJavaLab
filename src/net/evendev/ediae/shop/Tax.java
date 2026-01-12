package net.evendev.ediae.shop;

public class Tax {
	
	final protected static double REDUCED = 0.04;
	final protected static double HIGH = 0.21;
	
	
	public static double setReduced(double price) {
		return price += price * REDUCED;
	}
	
	public static double setHigh(double price) {
		return price += price * HIGH;
	}
}
